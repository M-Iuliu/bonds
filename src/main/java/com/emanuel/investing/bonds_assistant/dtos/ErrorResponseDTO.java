package com.emanuel.investing.bonds_assistant.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(name = "ErrorResponse", description = "Standard API error response payload used across validation, business, and server failures.")
public class ErrorResponseDTO {

    @Schema(name = "apiPath", description = "Request path that triggered the error.", example = "/bonds/RO-GOV-2032-5.25", requiredMode = Schema.RequiredMode.REQUIRED)
    private String apiPath;

    @Schema(name = "errorCode", description = "HTTP status code associated with the error.", example = "BAD_REQUEST", requiredMode = Schema.RequiredMode.REQUIRED)
    private HttpStatus errorCode;

    @Schema(name = "errorMessage", description = "Error message explaining why the request failed.", example = "Validation Error: cleanPrice must be positive", requiredMode = Schema.RequiredMode.REQUIRED)
    private String errorMessage;

    @Schema(name = "errorTime", description = "Timestamp when the error response was generated.", example = "2026-04-11T14:33:21", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime errorTime;

}
