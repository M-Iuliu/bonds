package com.emanuel.investing.bonds_assistant.constants;

/**
 * DayCountConvention Enum - Standard day count conventions used in bond markets
 * 
 * Day count conventions determine how interest accrues over time:
 * - ACT/360: Actual days / 360 days per year (money market convention)
 * - 30/360: Assumes 30 days per month, 360 days per year (bond market convention)
 * - ACT/ACT: Actual days / actual days per year (ISDA standard)
 */
public enum DayCountConvention {
    
    ACT_360("ACT/360", "Actual days / 360 days per year", "Money market, commercial paper"),
    
    THIRTY_360("30/360", "30 days per month / 360 days per year", "US corporate and municipal bonds"),
    
    ACT_ACT("ACT/ACT", "Actual days / actual days per year", "ISDA standard, government bonds");
    
    private final String convention;
    private final String description;
    private final String usage;
    
    DayCountConvention(String convention, String description, String usage) {
        this.convention = convention;
        this.description = description;
        this.usage = usage;
    }
    
    public String getConvention() {
        return convention;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getUsage() {
        return usage;
    }
}

