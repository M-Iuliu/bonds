package com.emanuel.investing.bonds_assistant.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;
import java.util.List;

@ConfigurationProperties(prefix = "bonds")
public record BondsProperties(
        Defaults defaults,
        Settlement settlement,
        Limits limits,
        Supported supported
) {

    public record Defaults(
            String currency,
            Integer couponFrequency,
            String dayCountConvention,
            Integer cleanPriceScale,
            Integer yieldScale,
            String roundingMode
    ) {
    }

    public record Settlement(
            Integer defaultDays,
            Rules rules
    ) {

        public record Rules(
                MarketRule us,
                RegionalRule eu,
                RegionalRule uk
        ) {
        }

        public record MarketRule(
                Integer government,
                Integer corporate,
                Integer municipal
        ) {
        }

        public record RegionalRule(
                Integer all
        ) {
        }
    }

    public record Limits(
            BigDecimal minCleanPrice,
            BigDecimal maxCleanPrice,
            BigDecimal minCouponRate,
            BigDecimal maxCouponRate,
            BigDecimal minFaceValue,
            BigDecimal maxFaceValue
    ) {
    }

    public record Supported(
            List<Integer> couponFrequencies,
            List<String> dayCountConventions,
            List<String> currencies
    ) {
    }
}
