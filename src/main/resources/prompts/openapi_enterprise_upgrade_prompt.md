# OpenAPI Enterprise Upgrade Prompt

Saved on: 2026-04-11

You are a senior backend architect and API documentation expert specialized in Spring Boot and OpenAPI 3.

Your task is to analyze the existing Spring Boot project and upgrade the Swagger/OpenAPI documentation to production-grade quality following industry best practices.

## CONTEXT

The project already includes:

* Spring Boot 3.x
* springdoc-openapi-starter-webmvc-ui
* Basic Swagger UI working at `/swagger-ui/index.html`
* OpenAPI JSON available at `/v3/api-docs`
* Existing annotations such as @OpenAPIDefinition, @Operation, @ApiResponse, @Schema

The goal is NOT to make Swagger work, but to make it **complete, consistent, and enterprise-ready**.

---

## OBJECTIVES

### 1. Global API Documentation

Ensure the OpenAPI definition includes:

* Title, version, and clear business-oriented description
* Contact information
* License (if applicable)
* Server definitions (dev/local environment)
* High-level explanation of the domain (bonds, pricing, yield, etc.)

---

### 2. Controller-Level Documentation

For ALL controllers:

* Add meaningful `@Tag` annotations (group by business capability, not technical layer)
* Each endpoint must include:

  * `@Operation` with:

    * Clear summary (1 line, business-focused)
    * Detailed description (what it does, not how)
  * `@ApiResponses` including:

    * Success responses (200, 201, 204)
    * Common error responses (400, 404, 500)
  * Explicit response schemas

---

### 3. Request & Response Modeling

For ALL DTOs:

* Use `@Schema` on class level:

  * Rename schemas to business-friendly names (e.g., "Bond", not "BondDTO")
  * Add clear descriptions
* For each field:

  * Add description
  * Add example values
  * Mark required fields explicitly
* Ensure consistency between DTOs and API responses

---

### 4. Error Handling Documentation

* Standardize error response structure (ErrorResponseDTO)
* Document it globally and reuse it across endpoints
* Include:

  * errorCode
  * errorMessage
  * timestamp
  * path (if available)
* Reference this schema in all error responses

---

### 5. Validation & Constraints

* Reflect validation rules in Swagger:

  * @NotNull, @Size, etc.
* Ensure these appear correctly in schema definitions

---

### 6. Consistency Rules

Enforce:

* Consistent naming across all endpoints and DTOs
* No generic or vague descriptions
* No missing response documentation
* No duplicated or conflicting schema names

---

### 7. Optional (Advanced but Recommended)

If not present, suggest or implement:

* Security scheme (e.g., Bearer JWT) in OpenAPI
* Grouping endpoints by tags logically (Bonds, Pricing, Admin, etc.)
* Reusable components for responses

---

## OUTPUT REQUIREMENTS

* Modify the existing code directly (annotations, configs, DTOs)
* Do NOT break existing functionality
* Keep code clean and readable
* Avoid overengineering
* Use only standard OpenAPI / springdoc annotations

---

## SUCCESS CRITERIA

Swagger UI should:

* Be readable by a non-developer (business clarity)
* Clearly describe each endpoint’s purpose
* Show meaningful examples
* Have consistent and reusable schemas
* Look like production-grade API documentation

---

Proceed step by step and improve the existing implementation.
Do NOT remove existing working functionality unless incorrect.

