package com.emanuel.investing.bonds_assistant.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@RefreshScope
@ConfigurationProperties(prefix = "bonds")
public class BondsProperties {

    private Defaults defaults;
    private Settlement settlement;
    private Limits limits;
    private Supported supported;

    @Getter
    @Setter
    public static class Defaults {
        private String currency;
        private Integer couponFrequency;
        private String dayCountConvention;
        private Integer cleanPriceScale;
        private Integer yieldScale;
        private String roundingMode;
    }

    @Getter
    @Setter
    public static class Settlement {
        private Integer defaultDays;
        private Rules rules;

        @Getter
        @Setter
        public static class Rules {
            private MarketRule us;
            private RegionalRule eu;
            private RegionalRule uk;
        }

        @Getter
        @Setter
        public static class MarketRule {
            private Integer government;
            private Integer corporate;
            private Integer municipal;
        }

        @Getter
        @Setter
        public static class RegionalRule {
            private Integer all;
        }
    }

    @Getter
    @Setter
    public static class Limits {
        private BigDecimal minCleanPrice;
        private BigDecimal maxCleanPrice;
        private BigDecimal minCouponRate;
        private BigDecimal maxCouponRate;
        private BigDecimal minFaceValue;
        private BigDecimal maxFaceValue;
    }

    @Getter
    @Setter
    public static class Supported {
        private List<Integer> couponFrequencies;
        private List<String> dayCountConventions;
        private List<String> currencies;
    }
}
