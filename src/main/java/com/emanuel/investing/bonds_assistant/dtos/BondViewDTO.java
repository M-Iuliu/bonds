package com.emanuel.investing.bonds_assistant.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(name = "BondView", description = "Response model exposing computed bond pricing and yield metrics.")
public class BondViewDTO {

    @Schema(name = "bondName", description = "Business identifier and display name of the bond.", example = "RO-GOV-2032-5.25", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bondName;

    @Schema(name = "cleanPrice", description = "Clean price of the bond, excluding accrued interest.", example = "98.45", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal cleanPrice;

    @Schema(name = "dirtyPrice", description = "Dirty price calculated as cleanPrice plus accruedInterest.", example = "99.10", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal dirtyPrice;

    @Schema(name = "accruedInterest", description = "Accrued coupon interest from last coupon date to settlement date.", example = "0.65", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal accruedInterest;

    @Schema(name = "couponRate", description = "Coupon rate expressed as decimal.", example = "0.0525", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal couponRate;

    @Schema(name = "currentYield", description = "Current yield calculated with dirty price as denominator.", example = "0.0530", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal currentYield;

    @Schema(name = "faceValue", description = "Nominal value repaid at maturity.", example = "100.00", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal faceValue;

    @Schema(name = "discountBond", description = "True when bond price is below face value.", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
    private boolean discountBond;

    @Schema(name = "premiumBond", description = "True when bond price is above face value.", example = "false", requiredMode = Schema.RequiredMode.REQUIRED)
    private boolean premiumBond;
}
