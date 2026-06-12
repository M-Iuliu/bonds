package com.emanuel.investing.bonds_assistant.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(name = "Response", description = "Standard API response wrapper for successful state-changing operations.")
public class ResponseDTO {

    @Schema(name = "statusCode", description = "HTTP status code returned by the API.", example = "OK", requiredMode = Schema.RequiredMode.REQUIRED)
    private HttpStatus statusCode;

    @Schema(name = "statusMessage", description = "Human-readable status message.", example = "Bond updated successfully", requiredMode = Schema.RequiredMode.REQUIRED)
    private String statusMessage;

}
