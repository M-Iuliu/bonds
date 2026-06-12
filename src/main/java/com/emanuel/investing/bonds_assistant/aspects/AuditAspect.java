package com.emanuel.investing.bonds_assistant.aspects;

import com.emanuel.investing.bonds_assistant.models.BaseEntity;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Custom Auditing Aspect using AOP (Aspect-Oriented Programming)
 *
 * This component replaces Spring Data JPA's automatic auditing with custom annotations
 * for more granular control over audit operations.
 *
 * USAGE:
 * - Annotate service methods with @Create, @Update, or @Delete
 * - This aspect will intercept and automatically populate audit fields
 *
 * AUDIT OPERATIONS:
 * - @Create  → Sets: createdAt, createdBy, active=true (idempotent)
 * - @Update  → Sets: updatedAt, updatedBy (with protection checks)
 * - @Delete  → Sets: deletedAt, deletedBy, active=false (soft delete)
 *
 * FEATURES:
 * - Idempotency: CREATE won't overwrite existing createdAt
 * - Protection: UPDATE warns if entity has no createdAt
 * - Logging: All operations logged at DEBUG level
 * - Security Ready: Integrated with Spring Security for user resolution
 *
 * EXAMPLE:
 * {@code
 * @Service
 * public class BondsService {
 *     @Create
 *     public void createBond(BondDTO dto) {
 *         Bonds bond = mapper.mapToBonds(dto);
 *         repository.save(bond); // Audit fields are already set
 *     }
 * }
 * }
 */
@Aspect
@Component
public class AuditAspect {

    private static final Logger log = LoggerFactory.getLogger(AuditAspect.class);

    /**
     * Intercepts methods annotated with @Create
     * Sets: createdAt, createdBy, active=true (with idempotency protection)
     */
    @Before("@annotation(aspects.annotations.Create)")
    public void auditCreate(JoinPoint joinPoint) {
        audit(joinPoint, AuditType.CREATE);
    }

    /**
     * Intercepts methods annotated with @Update
     * Sets: updatedAt, updatedBy (with data consistency checks)
     */
    @Before("@annotation(aspects.annotations.Update)")
    public void auditUpdate(JoinPoint joinPoint) {
        audit(joinPoint, AuditType.UPDATE);
    }

    /**
     * Intercepts methods annotated with @Delete
     * Sets: deletedAt, deletedBy, active=false (soft delete)
     */
    @Before("@annotation(aspects.annotations.Delete)")
    public void auditDelete(JoinPoint joinPoint) {
        audit(joinPoint, AuditType.DELETE);
    }

    /**
     * Core auditing logic that processes BaseEntity arguments
     *
     * Implements:
     * - Idempotency for CREATE operations
     * - Data consistency checks for UPDATE operations
     * - Comprehensive audit logging
     *
     * @param joinPoint The method join point
     * @param type The audit operation type (CREATE, UPDATE, DELETE)
     */
    private void audit(JoinPoint joinPoint, AuditType type) {
        LocalDateTime now = LocalDateTime.now();
        String user = getCurrentUser();

        for (Object arg : joinPoint.getArgs()) {
            if (arg instanceof BaseEntity entity) {

                switch (type) {

                    case CREATE -> {
                        // ✅ Idempotency: do not overwrite if already exists
                        if (entity.getCreatedAt() == null) {
                            entity.setCreatedAt(now);
                            entity.setCreatedBy(user);
                        }
                        entity.setActive(true);

                        log.debug("Audit CREATE applied to {} by {}", entity.getClass().getSimpleName(), user);
                    }

                    case UPDATE -> {
                        // ✅ Protection: warn if update without create
                        if (entity.getCreatedAt() == null) {
                            log.warn("Updating entity without createdAt set: {}", entity.getClass().getSimpleName());
                        }

                        entity.setUpdatedAt(now);
                        entity.setUpdatedBy(user);

                        log.debug("Audit UPDATE applied to {} by {}", entity.getClass().getSimpleName(), user);
                    }

                    case DELETE -> {
                        entity.setDeletedAt(now);
                        entity.setDeletedBy(user);
                        entity.setActive(false);

                        log.debug("Audit DELETE applied to {} by {}", entity.getClass().getSimpleName(), user);
                    }
                }
            }
        }
    }

    /**
     * Resolves the current user performing the audit operation.
     *
     * FEATURES:
     * - Attempts to extract user from Spring Security context
     * - Falls back to "SYSTEM" if no authenticated user
     * - Gracefully handles missing security context
     * - Filters out anonymous user
     *
     * @return Current authenticated user name, or "SYSTEM" if no user context available
     */
    private String getCurrentUser() {
        try {
            var context = org.springframework.security.core.context.SecurityContextHolder.getContext();
            var auth = context.getAuthentication();

            if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
                return auth.getName();
            }
        } catch (Exception ex) {
            log.debug("Security context not available, falling back to SYSTEM");
        }

        return "SYSTEM";
    }
}
