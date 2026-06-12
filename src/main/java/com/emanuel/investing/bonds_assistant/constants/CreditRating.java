package com.emanuel.investing.bonds_assistant.constants;

/**
 * CreditRating Enum - Standard credit ratings
 * 
 * Aligned with S&P Global Ratings:
 * - AAA to AA: Highest quality
 * - A to BBB: Upper-medium to medium grade (Investment Grade threshold: BBB-)
 * - BB to B: Lower-medium to low grade (Below Investment Grade / High Yield)
 * - CCC to C: Highly speculative
 * - D: In default
 * 
 * Investment Grade: BBB- and above
 * High Yield (Junk): Below BBB-
 */
public enum CreditRating {
    
    // Investment Grade
    AAA("AAA", "Highest quality", true),
    AA("AA", "Very high quality", true),
    A("A", "High quality", true),
    BBB("BBB", "Upper-medium quality (Investment Grade)", true),
    
    // High Yield / Below Investment Grade
    BB("BB", "Lower-medium quality (High Yield)", false),
    B("B", "Low quality (High Yield)", false),
    CCC("CCC", "Highly speculative", false),
    CC("CC", "Highly speculative", false),
    C("C", "Highly speculative", false),
    D("D", "In default", false);
    
    private final String rating;
    private final String description;
    private final boolean isInvestmentGrade;
    
    CreditRating(String rating, String description, boolean isInvestmentGrade) {
        this.rating = rating;
        this.description = description;
        this.isInvestmentGrade = isInvestmentGrade;
    }
    
    public String getRating() {
        return rating;
    }
    
    public String getDescription() {
        return description;
    }
    
    public boolean isInvestmentGrade() {
        return isInvestmentGrade;
    }
    
    /**
     * Check if rating is speculative
     */
    public boolean isSpeculative() {
        return this == CCC || this == CC || this == C || this == D;
    }
    
    /**
     * Check if rating is in default
     */
    public boolean isInDefault() {
        return this == D;
    }
}

