package com.emanuel.investing.bonds_assistant.validators;

import com.emanuel.investing.bonds_assistant.constants.BondType;
import com.emanuel.investing.bonds_assistant.constants.CreditRating;
import com.emanuel.investing.bonds_assistant.constants.DayCountConvention;
import com.emanuel.investing.bonds_assistant.dtos.BondDTO;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class BondValidator {

    private static final Set<String> VALID_CURRENCIES = new HashSet<>(Arrays.asList(
            "USD", "EUR", "GBP", "JPY", "CHF", "CAD", "AUD", "NZD", "CNY", "INR"
    ));

    private static final Set<Integer> VALID_COUPON_FREQUENCIES = new HashSet<>(Arrays.asList(1, 2, 4));

    public static void validate(BondDTO bond) {
        if (bond == null) {
            throw new IllegalArgumentException("BondDTO cannot be null");
        }

        // Validate bondName
        validateBondName(bond.getBondName());

        // Validate bondType (enum)
        validateBondType(bond.getBondType());

        // Validate issuer
        validateIssuer(bond.getIssuer());

        // Validate creditRating (optional, enum)
        validateCreditRating(bond.getCreditRating());

        // Validate currency
        validateCurrency(bond.getCurrency());

        // Validate cleanPrice
        validateCleanPrice(bond.getCleanPrice());

        // Validate couponRate
        validateCouponRate(bond.getCouponRate());

        // Validate faceValue
        validateFaceValue(bond.getFaceValue());

        // Validate yieldToMaturity (optional)
        validateYieldToMaturity(bond.getYieldToMaturity());

        // Validate issueDate
        validateIssueDate(bond.getIssueDate());

        // Validate maturityDate
        validateMaturityDate(bond.getMaturityDate());

        // Validate date logic
        validateDateLogic(bond.getIssueDate(), bond.getMaturityDate());

        // Validate couponFrequency
        validateCouponFrequency(bond.getCouponFrequency());

        // Validate dayCountConvention (enum)
        validateDayCountConvention(bond.getDayCountConvention());
    }

    private static void validateBondName(String bondName) {
        if (bondName == null || bondName.trim().isEmpty()) {
            throw new IllegalArgumentException("bondName must not be null or empty");
        }
    }

    private static void validateBondType(BondType bondType) {
        if (bondType == null) {
            throw new IllegalArgumentException("bondType must not be null");
        }
        // BondType enum guarantees valid values - no additional validation needed
    }

    private static void validateIssuer(String issuer) {
        if (issuer == null || issuer.trim().isEmpty()) {
            throw new IllegalArgumentException("issuer must not be null or empty");
        }
    }

    private static void validateCreditRating(CreditRating creditRating) {
        if (creditRating == null) {
            throw new IllegalArgumentException("creditRating must not be null");
        }
    }

    private static void validateCurrency(String currency) {
        if (currency == null || currency.trim().isEmpty()) {
            throw new IllegalArgumentException("currency must not be null or empty");
        }
        if (!VALID_CURRENCIES.contains(currency.toUpperCase())) {
            throw new IllegalArgumentException(
                    "currency must be a valid ISO code, got: " + currency
            );
        }
    }

    private static void validateCleanPrice(BigDecimal cleanPrice) {
        if (cleanPrice == null) {
            throw new IllegalArgumentException("cleanPrice must not be null");
        }
        if (cleanPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("cleanPrice must be positive (> 0), got: " + cleanPrice);
        }
    }

    private static void validateCouponRate(BigDecimal couponRate) {
        if (couponRate == null) {
            throw new IllegalArgumentException("couponRate must not be null");
        }
        if (couponRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("couponRate must be >= 0, got: " + couponRate);
        }
        if (couponRate.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("couponRate must be <= 1 (100%), got: " + couponRate);
        }
    }

    private static void validateFaceValue(BigDecimal faceValue) {
        if (faceValue == null) {
            throw new IllegalArgumentException("faceValue must not be null");
        }
        if (faceValue.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("faceValue must be positive (> 0), got: " + faceValue);
        }
    }

    private static void validateYieldToMaturity(BigDecimal yieldToMaturity) {
        if (yieldToMaturity != null && yieldToMaturity.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("yieldToMaturity must be >= 0, got: " + yieldToMaturity);
        }
    }

    private static void validateIssueDate(java.util.Date issueDate) {
        if (issueDate == null) {
            throw new IllegalArgumentException("issueDate must not be null");
        }
    }

    private static void validateMaturityDate(java.util.Date maturityDate) {
        if (maturityDate == null) {
            throw new IllegalArgumentException("maturityDate must not be null");
        }
    }

    private static void validateDateLogic(java.util.Date issueDate, java.util.Date maturityDate) {
        if (issueDate != null && maturityDate != null && maturityDate.before(issueDate)) {
            throw new IllegalArgumentException("maturityDate must be after issueDate");
        }
    }

    private static void validateCouponFrequency(Integer couponFrequency) {
        if (couponFrequency == null) {
            throw new IllegalArgumentException("couponFrequency must not be null");
        }
        if (!VALID_COUPON_FREQUENCIES.contains(couponFrequency)) {
            throw new IllegalArgumentException(
                    "couponFrequency must be one of: " + VALID_COUPON_FREQUENCIES + ", got: " + couponFrequency
            );
        }
    }

    private static void validateDayCountConvention(DayCountConvention dayCountConvention) {
        if (dayCountConvention == null) {
            throw new IllegalArgumentException("dayCountConvention must not be null");
        }
        // DayCountConvention enum guarantees valid values - no additional validation needed
    }
}

