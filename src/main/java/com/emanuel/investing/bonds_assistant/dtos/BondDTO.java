package com.emanuel.investing.bonds_assistant.dtos;

import com.emanuel.investing.bonds_assistant.constants.BondType;
import com.emanuel.investing.bonds_assistant.constants.CreditRating;
import com.emanuel.investing.bonds_assistant.constants.DayCountConvention;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Month;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(name = "Bond", description = "Request model used to create or update a bond with validated financial and schedule fields.")
public class BondDTO {

    @NotBlank(message = "bondName must not be empty")
    @Schema(name = "bondName", description = "Business identifier and display name of the bond.", example = "RO-GOV-2032-5.25", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bondName;

    @NotNull(message = "bondType must not be null")
    @Schema(name = "bondType", description = "Bond classification type.", example = "GOVERNMENT_TREASURY", requiredMode = Schema.RequiredMode.REQUIRED)
    private BondType bondType;

    @NotBlank(message = "issuer must not be empty")
    @Schema(name = "issuer", description = "Name of the issuing institution.", example = "Romanian Ministry of Finance", requiredMode = Schema.RequiredMode.REQUIRED)
    private String issuer;

    @Schema(name = "creditRating", description = "External credit rating of the bond, if available.", example = "BBB", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private CreditRating creditRating;

    @NotNull(message = "issueDate must not be null")
    @Schema(name = "issueDate", description = "Bond issuance date.", example = "2024-01-15", type = "string", format = "date", requiredMode = Schema.RequiredMode.REQUIRED)
    private Date issueDate;

    @NotNull(message = "maturityDate must not be null")
    @Schema(name = "maturityDate", description = "Bond maturity date, must be after issueDate.", example = "2032-01-15", type = "string", format = "date", requiredMode = Schema.RequiredMode.REQUIRED)
    private Date maturityDate;

    @NotBlank(message = "currency must not be empty")
    @Size(min = 3, max = 3, message = "currency must be a 3-letter ISO code")
    @Schema(name = "currency", description = "ISO 4217 currency code used for pricing and settlement.", example = "EUR", minLength = 3, maxLength = 3, requiredMode = Schema.RequiredMode.REQUIRED)
    private String currency;

    @NotNull(message = "cleanPrice must not be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "cleanPrice must be positive")
    @Schema(name = "cleanPrice", description = "Clean price of the bond, excluding accrued interest.", example = "98.45", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal cleanPrice;

    @NotNull(message = "couponRate must not be null")
    @DecimalMin(value = "0.0", inclusive = true, message = "couponRate must be >= 0")
    @DecimalMax(value = "1.0", inclusive = true, message = "couponRate must be <= 1")
    @Schema(name = "couponRate", description = "Coupon rate expressed as decimal (for example 0.05 for 5%).", example = "0.0525", minimum = "0.0", maximum = "1.0", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal couponRate;

    @NotNull(message = "faceValue must not be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "faceValue must be positive")
    @Schema(name = "faceValue", description = "Nominal value repaid at maturity.", example = "100.00", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal faceValue;

    @DecimalMin(value = "0.0", inclusive = true, message = "yieldToMaturity must be >= 0")
    @Schema(name = "yieldToMaturity", description = "Yield to maturity value, if provided.", example = "0.061", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private BigDecimal yieldToMaturity;

    @NotNull(message = "couponFrequency must not be null")
    @Min(value = 1, message = "couponFrequency must be at least 1")
    @Max(value = 12, message = "couponFrequency must be at most 12")
    @Schema(name = "couponFrequency", description = "Number of coupon payments per year.", example = "2", allowableValues = {"1", "2", "4", "12"}, requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer couponFrequency;

    @NotNull(message = "couponDayOfMonth must not be null")
    @Min(value = 1, message = "couponDayOfMonth must be between 1 and 31")
    @Max(value = 31, message = "couponDayOfMonth must be between 1 and 31")
    @Schema(name = "couponDayOfMonth", description = "Day of month used for coupon payment schedule.", example = "15", minimum = "1", maximum = "31", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer couponDayOfMonth;

    @Schema(name = "couponMonth", description = "Coupon month used for annual structures when applicable.", example = "JANUARY", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Month couponMonth;

    @NotNull(message = "dayCountConvention must not be null")
    @Schema(name = "dayCountConvention", description = "Day count convention used for accrued interest calculation.", example = "ACT_360", requiredMode = Schema.RequiredMode.REQUIRED)
    private DayCountConvention dayCountConvention;

}
