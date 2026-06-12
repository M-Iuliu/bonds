package validators;

import com.emanuel.investing.bonds_assistant.constants.BondType;
import com.emanuel.investing.bonds_assistant.constants.CreditRating;
import com.emanuel.investing.bonds_assistant.constants.DayCountConvention;
import com.emanuel.investing.bonds_assistant.dtos.BondDTO;
import com.emanuel.investing.bonds_assistant.validators.BondValidator;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Example test cases demonstrating BondValidator usage
 * These tests show both valid and invalid bond data scenarios
 */
public class BondValidatorExamples {

    /**
     * Valid bond - should pass all validations
     */
    public static void testValidBond() {
        BondDTO validBond = new BondDTO();
        validBond.setBondName("US Treasury 10Y");
        validBond.setBondType(BondType.valueOf("GOVERNMENT"));
        validBond.setIssuer("US Government");
        validBond.setCreditRating(CreditRating.valueOf("AAA"));
        validBond.setCurrency("USD");
        validBond.setCleanPrice(new BigDecimal("99.50"));
        validBond.setCouponRate(new BigDecimal("0.035"));
        validBond.setFaceValue(new BigDecimal("100.00"));
        validBond.setYieldToMaturity(new BigDecimal("0.036"));
        validBond.setIssueDate(new Date(120, 2, 29)); // 2020-03-29
        validBond.setMaturityDate(new Date(130, 2, 29)); // 2030-03-29
        validBond.setCouponFrequency(2);
        validBond.setDayCountConvention(DayCountConvention.valueOf("ACT/ACT"));

        try {
            BondValidator.validate(validBond);
            System.out.println("✓ Valid bond passed validation");
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
        }
    }

    /**
     * Invalid bond - null cleanPrice
     */
    public static void testNullCleanPrice() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setCleanPrice(null);

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for null cleanPrice");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "cleanPrice must not be null"
        }
    }

    /**
     * Invalid bond - negative cleanPrice
     */
    public static void testNegativeCleanPrice() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setCleanPrice(new BigDecimal("-50.00"));

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for negative cleanPrice");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "cleanPrice must be positive (> 0), got: -50.00"
        }
    }

    /**
     * Invalid bond - couponRate > 1 (100%)
     */
    public static void testCouponRateTooHigh() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setCouponRate(new BigDecimal("1.50"));

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for couponRate > 1");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "couponRate must be <= 1 (100%), got: 1.50"
        }
    }

    /**
     * Invalid bond - invalid bond type
     */
    public static void testInvalidBondType() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setBondType(BondType.valueOf("INVALID_TYPE"));

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for invalid bond type");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "bondType must be one of: [...], got: INVALID_TYPE"
        }
    }

    /**
     * Invalid bond - maturityDate before issueDate
     */
    public static void testInvalidDateLogic() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setIssueDate(new Date(130, 2, 29)); // 2030-03-29
        invalidBond.setMaturityDate(new Date(120, 2, 29)); // 2020-03-29

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for maturityDate before issueDate");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "maturityDate must be after issueDate"
        }
    }

    /**
     * Invalid bond - invalid coupon frequency
     */
    public static void testInvalidCouponFrequency() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setCouponFrequency(3); // Only 1, 2, 4 are valid

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for invalid coupon frequency");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "couponFrequency must be one of: [1, 2, 4], got: 3"
        }
    }

    /**
     * Invalid bond - invalid day count convention
     */
    public static void testInvalidDayCountConvention() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setDayCountConvention(DayCountConvention.valueOf("INVALID_CONVENTION"));

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for invalid day count convention");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "dayCountConvention must be one of: [ACT/360, 30/360, ACT/ACT], got: INVALID_CONVENTION"
        }
    }

    /**
     * Invalid bond - invalid currency code
     */
    public static void testInvalidCurrency() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setCurrency("ZZZ"); // Invalid ISO code

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for invalid currency");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "currency must be a valid ISO code, got: ZZZ"
        }
    }

    /**
     * Invalid bond - null bondName
     */
    public static void testNullBondName() {
        BondDTO invalidBond = createBaseBond();
        invalidBond.setBondName(null);

        try {
            BondValidator.validate(invalidBond);
            System.out.println("✗ Should have thrown exception for null bondName");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Caught expected error: " + e.getMessage());
            // Expected: "bondName must not be null or empty"
        }
    }

    /**
     * Valid bond - optional creditRating can be omitted
     */
    public static void testOptionalCreditRating() {
        BondDTO validBond = createBaseBond();
        validBond.setCreditRating(null); // Optional field

        try {
            BondValidator.validate(validBond);
            System.out.println("✓ Bond with no creditRating passed validation");
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
        }
    }

    /**
     * Helper method to create a basic valid bond for reuse in tests
     */
    private static BondDTO createBaseBond() {
        BondDTO bond = new BondDTO();
        bond.setBondName("Test Bond");
        bond.setBondType(BondType.valueOf("CORPORATE"));
        bond.setIssuer("Test Issuer");
        bond.setCreditRating(CreditRating.valueOf("BBB"));
        bond.setCurrency("USD");
        bond.setCleanPrice(new BigDecimal("100.00"));
        bond.setCouponRate(new BigDecimal("0.05"));
        bond.setFaceValue(new BigDecimal("100.00"));
        bond.setYieldToMaturity(new BigDecimal("0.05"));
        bond.setIssueDate(new Date(120, 0, 1)); // 2020-01-01
        bond.setMaturityDate(new Date(130, 0, 1)); // 2030-01-01
        bond.setCouponFrequency(2);
        bond.setDayCountConvention(DayCountConvention.valueOf("30/360"));
        return bond;
    }

    /**
     * Run all example tests
     */
    public static void main(String[] args) {
        System.out.println("=== Bond Validator Test Examples ===\n");

        System.out.println("Test 1: Valid Bond");
        testValidBond();

        System.out.println("\nTest 2: Null Clean Price");
        testNullCleanPrice();

        System.out.println("\nTest 3: Negative Clean Price");
        testNegativeCleanPrice();

        System.out.println("\nTest 4: Coupon Rate Too High");
        testCouponRateTooHigh();

        System.out.println("\nTest 5: Invalid Bond Type");
        testInvalidBondType();

        System.out.println("\nTest 6: Invalid Date Logic");
        testInvalidDateLogic();

        System.out.println("\nTest 7: Invalid Coupon Frequency");
        testInvalidCouponFrequency();

        System.out.println("\nTest 8: Invalid Day Count Convention");
        testInvalidDayCountConvention();

        System.out.println("\nTest 9: Invalid Currency");
        testInvalidCurrency();

        System.out.println("\nTest 10: Null Bond Name");
        testNullBondName();

        System.out.println("\nTest 11: Optional Credit Rating (Null)");
        testOptionalCreditRating();

        System.out.println("\n=== All Tests Complete ===");
    }
}

