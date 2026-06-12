package com.emanuel.investing.bonds_assistant.services;

import com.emanuel.investing.bonds_assistant.constants.DayCountConvention;
import com.emanuel.investing.bonds_assistant.exceptions.BondsError;
import com.emanuel.investing.bonds_assistant.exceptions.BondsException;
import com.emanuel.investing.bonds_assistant.models.Bonds;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Month;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class BondProcessingService {

    public BigDecimal calculateYieldToMaturity(Bonds bond, BigDecimal cleanPrice) {
        // Calculate YTM (annual compounding) from price, coupon, maturity and face value
        if (cleanPrice == null || cleanPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BondsException(BondsError.INVALID_PRICE);
        }

        if (bond.getFaceValue() == null || bond.getFaceValue().compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        double faceValue = bond.getFaceValue().doubleValue();
        double annualCoupon = bond.getCouponRate() == null ? 0.0 : bond.getCouponRate().doubleValue();
        double price = cleanPrice.doubleValue();

        if (bond.getMaturityDate() == null) {
            return BigDecimal.ZERO;
        }

        LocalDate today = LocalDate.now();
        LocalDate maturity = bond.getMaturityDate()
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        long daysToMaturity = ChronoUnit.DAYS.between(today, maturity);
        if (daysToMaturity <= 0) {
            return BigDecimal.ZERO;
        }

        double yearsToMaturity = daysToMaturity / 365.0;
        int n = (int) Math.max(1, Math.ceil(yearsToMaturity));

        double ytm = calculateYTMIterative(price, annualCoupon, faceValue, n);
        return BigDecimal.valueOf(ytm).setScale(6, RoundingMode.HALF_UP);
    }

    private double calculateYTMIterative(double cleanPrice, double annualCoupon, double faceValue, int n) {
        if (annualCoupon == 0.0) {
            // Zero-coupon approximation
            return Math.pow(faceValue / cleanPrice, 1.0 / n) - 1.0;
        }

        // Newton-Raphson solve: price(y) = sum(C/(1+y)^t) + FV/(1+y)^n
        double y = 0.05; // initial guess 5%
        for (int iter = 0; iter < 50; iter++) {
            double f = -cleanPrice;
            double df = 0.0;

            for (int t = 1; t <= n; t++) {
                double denom = Math.pow(1.0 + y, t);
                f += annualCoupon / denom;
                df += -t * annualCoupon / (denom * (1.0 + y));
            }

            double denomN = Math.pow(1.0 + y, n);
            f += faceValue / denomN;
            df += -n * faceValue / (denomN * (1.0 + y));

            if (Math.abs(df) < 1e-12) {
                break;
            }

            double nextY = y - (f / df);
            if (Double.isNaN(nextY) || Double.isInfinite(nextY)) {
                break;
            }

            if (nextY < -0.999) {
                nextY = -0.999;
            }
            if (nextY > 10.0) {
                nextY = 10.0;
            }

            if (Math.abs(nextY - y) < 1e-10) {
                y = nextY;
                break;
            }

            y = nextY;
        }

        return y;
    }

    public BigDecimal computeAccruedInterest(Bonds bond, LocalDate settlementDate) {
        if (bond.getCouponRate() == null || bond.getCouponRate().compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        LocalDate lastCouponDate = getLastCouponDate(bond, settlementDate);
        LocalDate nextCouponDate = getNextCouponDate(bond, settlementDate);

        long daysSinceLastCoupon = ChronoUnit.DAYS.between(lastCouponDate, settlementDate);
        long daysInPeriod = ChronoUnit.DAYS.between(lastCouponDate, nextCouponDate);

        if (daysInPeriod == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal dayCountFraction = calculateDayCountFraction(bond.getDayCountConvention(), daysSinceLastCoupon, daysInPeriod);

        BigDecimal couponPayment = bond.getCouponRate().multiply(bond.getFaceValue()).divide(BigDecimal.valueOf(bond.getCouponFrequency()), 6, RoundingMode.HALF_UP);

        return couponPayment.multiply(dayCountFraction);
    }

    public LocalDate getLastCouponDate(Bonds bond, LocalDate settlementDate) {
        List<LocalDate> couponDates = generateCouponSchedule(bond);
        LocalDate lastCoupon = null;
        for (LocalDate date : couponDates) {
            if (!date.isAfter(settlementDate)) {
                lastCoupon = date;
            } else {
                break;
            }
        }
        return lastCoupon;
    }

    public LocalDate getNextCouponDate(Bonds bond, LocalDate settlementDate) {
        List<LocalDate> couponDates = generateCouponSchedule(bond);
        for (LocalDate date : couponDates) {
            if (date.isAfter(settlementDate)) {
                return date;
            }
        }
        return null; // No next coupon if matured
    }

    private List<LocalDate> generateCouponSchedule(Bonds bond) {
        List<LocalDate> couponDates = new ArrayList<>();
        LocalDate issueDate = bond.getIssueDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate maturityDate = bond.getMaturityDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        int frequency = bond.getCouponFrequency();
        int monthsBetween = 12 / frequency;

        LocalDate firstCouponDate = calculateFirstCouponDate(bond, issueDate);

        LocalDate current = firstCouponDate;
        while (!current.isAfter(maturityDate)) {
            couponDates.add(current);
            current = current.plusMonths(monthsBetween);
        }

        return couponDates;
    }

    private LocalDate calculateFirstCouponDate(Bonds bond, LocalDate issueDate) {
        if (bond.getCouponDayOfMonth() != null) {
            int day = bond.getCouponDayOfMonth();
            Month month = bond.getCouponMonth() != null ? bond.getCouponMonth() : issueDate.getMonth();
            int year = issueDate.getYear();

            LocalDate candidate = LocalDate.of(year, month, Math.min(day, month.length(year % 4 == 0 && (year % 100 != 0 || year % 400 == 0))));
            if (candidate.isBefore(issueDate)) {
                candidate = candidate.plusYears(1);
            }
            return candidate;
        } else {
            // Default to issue date + frequency
            return issueDate.plusMonths(12 / bond.getCouponFrequency());
        }
    }

    private BigDecimal calculateDayCountFraction(DayCountConvention convention, long daysNumerator, long daysDenominator) {
        if (convention == null) {
            // Default to ACT/ACT if no convention specified
            return BigDecimal.valueOf(daysNumerator).divide(BigDecimal.valueOf(daysDenominator), 6, RoundingMode.HALF_UP);
        }

        return switch (convention) {
            case ACT_360 -> BigDecimal.valueOf(daysNumerator).divide(BigDecimal.valueOf(360), 6, RoundingMode.HALF_UP);
            case THIRTY_360 -> BigDecimal.valueOf(daysNumerator).divide(BigDecimal.valueOf(360), 6, RoundingMode.HALF_UP); // Simplified
            case ACT_ACT -> BigDecimal.valueOf(daysNumerator).divide(BigDecimal.valueOf(daysDenominator), 6, RoundingMode.HALF_UP);
        };
    }
}