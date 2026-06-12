package com.emanuel.investing.bonds_assistant.constants;

/**
 * BondType Enum - Official bond classification
 * 
 * Bond types are classified by issuer and credit quality:
 * 
 * GOVERNMENT BONDS:
 * - GOVERNMENT_TREASURY: Issued by national government treasury
 * - GOVERNMENT_MUNICIPAL: Issued by state/provincial/local government
 * - GOVERNMENT_AGENCY: Issued by government agencies/entities
 * 
 * CORPORATE BONDS:
 * - CORPORATE_INVESTMENT_GRADE: BBB- or higher (S&P), Baa3 or higher (Moody's)
 * - CORPORATE_HIGH_YIELD: Below investment grade (junk bonds)
 */
public enum BondType {
    
    // Government Bonds
    GOVERNMENT_TREASURY("Treasury Bond", "National government debt"),
    GOVERNMENT_MUNICIPAL("Municipal Bond", "State/Local government debt"),
    GOVERNMENT_AGENCY("Agency Bond", "Government agency debt"),
    
    // Corporate Bonds
    CORPORATE_INVESTMENT_GRADE("Corporate IG", "Corporate investment grade (BBB- or higher)"),
    CORPORATE_HIGH_YIELD("Corporate HY", "Corporate high yield/junk bonds (below BBB-)");
    
    private final String displayName;
    private final String description;
    
    BondType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * Check if bond type is government
     */
    public boolean isGovernment() {
        return this == GOVERNMENT_TREASURY || this == GOVERNMENT_MUNICIPAL || this == GOVERNMENT_AGENCY;
    }
    
    /**
     * Check if bond type is corporate
     */
    public boolean isCorporate() {
        return this == CORPORATE_INVESTMENT_GRADE || this == CORPORATE_HIGH_YIELD;
    }
    
    /**
     * Check if corporate bond is investment grade
     */
    public boolean isInvestmentGrade() {
        return this == CORPORATE_INVESTMENT_GRADE;
    }
}

