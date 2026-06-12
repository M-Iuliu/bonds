package com.emanuel.investing.bonds_assistant.models;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public class BaseEntity {
    
    /**
     * User who created this entity.
     * Set by @Create annotation via AuditAspect
     */
    @Column(updatable = false, nullable = false)
    private String createdBy;
    
    /**
     * Timestamp when entity was created.
     * Set by @Create annotation via AuditAspect
     */
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;
    
    /**
     * Timestamp when entity was last updated.
     * Set by @Update annotation via AuditAspect
     */
    @Column(insertable = false)
    private LocalDateTime updatedAt;
    
    /**
     * User who last updated this entity.
     * Set by @Update annotation via AuditAspect
     */
    @Column(insertable = false)
    private String updatedBy;
    
    /**
     * Timestamp when entity was soft-deleted.
     * Set by @Delete annotation via AuditAspect
     */
    @Column(nullable = true)
    private LocalDateTime deletedAt;
    
    /**
     * User who soft-deleted this entity.
     * Set by @Delete annotation via AuditAspect
     */
    @Column(nullable = true)
    private String deletedBy;
    
    /**
     * Soft delete flag. Active=true by default.
     * Set to false by @Delete annotation via AuditAspect
     */
    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean active;
}
