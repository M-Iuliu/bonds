package com.emanuel.investing.bonds_assistant.mappers;

import com.emanuel.investing.bonds_assistant.dtos.BondDTO;
import com.emanuel.investing.bonds_assistant.dtos.BondViewDTO;
import com.emanuel.investing.bonds_assistant.models.BondsPrices;
import com.emanuel.investing.bonds_assistant.models.Bonds;
import org.springframework.stereotype.Service;
import com.emanuel.investing.bonds_assistant.services.BondProcessingService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BondsMapperService {

    private final BondProcessingService bondProcessingService;

    public BondsMapperService(BondProcessingService bondProcessingService) {
        this.bondProcessingService = bondProcessingService;
    }

    public Bonds mapToBonds(BondDTO bondDTO) {
        // Create a new instance of the Bonds entity
        Bonds newBond = new Bonds();

        // Map simple fields
        newBond.setBondName(bondDTO.getBondName());
        newBond.setBondType(bondDTO.getBondType());
        newBond.setIssuer(bondDTO.getIssuer());
        newBond.setCreditRating(bondDTO.getCreditRating());
        newBond.setCurrency(bondDTO.getCurrency());
        newBond.setCouponRate(bondDTO.getCouponRate());
        newBond.setFaceValue(bondDTO.getFaceValue());

        // Map the Date fields
        newBond.setIssueDate(bondDTO.getIssueDate());
        newBond.setMaturityDate(bondDTO.getMaturityDate());

        // Map coupon schedule fields
        newBond.setCouponFrequency(bondDTO.getCouponFrequency());
        newBond.setCouponDayOfMonth(bondDTO.getCouponDayOfMonth());
        newBond.setCouponMonth(bondDTO.getCouponMonth());
        newBond.setDayCountConvention(bondDTO.getDayCountConvention());

        // Return
        return newBond;
    }

    public BondsPrices mapToBondsPrices(BondDTO bondDTO) {
        // Create a new instance of the BondPrices entity
        BondsPrices newBondPrices = new BondsPrices();

        // Map fields from DTO to BondPrices entity
        newBondPrices.setCleanPrice(bondDTO.getCleanPrice());
        newBondPrices.setYieldToMaturity(bondDTO.getYieldToMaturity());

        // Return
        return newBondPrices;
    }

    public BondDTO mapToBondDTO(Bonds bond) {
        BondDTO bondDTO = new BondDTO();
        bondDTO.setBondName(bond.getBondName());
        bondDTO.setBondType(bond.getBondType());
        bondDTO.setIssuer(bond.getIssuer());
        bondDTO.setCreditRating(bond.getCreditRating());
        bondDTO.setCurrency(bond.getCurrency());
        bondDTO.setCouponRate(bond.getCouponRate());
        bondDTO.setFaceValue(bond.getFaceValue());
        bondDTO.setIssueDate(bond.getIssueDate());
        bondDTO.setMaturityDate(bond.getMaturityDate());
        bondDTO.setCouponFrequency(bond.getCouponFrequency());
        bondDTO.setCouponDayOfMonth(bond.getCouponDayOfMonth());
        bondDTO.setCouponMonth(bond.getCouponMonth());
        bondDTO.setDayCountConvention(bond.getDayCountConvention());
        return bondDTO;
    }

    public BondDTO mapToBondDTO(Bonds bond, BondsPrices latestMarketData) {
        BondDTO bondDTO = mapToBondDTO(bond);

        if (latestMarketData != null) {
            bondDTO.setCleanPrice(latestMarketData.getCleanPrice());
            bondDTO.setYieldToMaturity(latestMarketData.getYieldToMaturity());
        }

        return bondDTO;
    }

    public List<BondDTO> mapToBondDTOList(List<Bonds> bonds) {
        return bonds.stream().map(this::mapToBondDTO).collect(Collectors.toList());
    }

    public void mapToExistingBond(Bonds existingBond, BondDTO bondDTO) {
        existingBond.setBondName(bondDTO.getBondName());
        existingBond.setBondType(bondDTO.getBondType());
        existingBond.setIssuer(bondDTO.getIssuer());
        existingBond.setCreditRating(bondDTO.getCreditRating());
        existingBond.setCurrency(bondDTO.getCurrency());
        existingBond.setCouponRate(bondDTO.getCouponRate());
        existingBond.setFaceValue(bondDTO.getFaceValue());
        existingBond.setIssueDate(bondDTO.getIssueDate());
        existingBond.setMaturityDate(bondDTO.getMaturityDate());
        existingBond.setCouponFrequency(bondDTO.getCouponFrequency());
        existingBond.setCouponDayOfMonth(bondDTO.getCouponDayOfMonth());
        existingBond.setCouponMonth(bondDTO.getCouponMonth());
        existingBond.setDayCountConvention(bondDTO.getDayCountConvention());
    }

    public BondViewDTO mapToBondViewDTO(Bonds bond, BondsPrices latestMarketData) {
        BondViewDTO bondViewDTO = new BondViewDTO();
        bondViewDTO.setBondName(bond.getBondName());
        bondViewDTO.setCouponRate(bond.getCouponRate());
        bondViewDTO.setFaceValue(bond.getFaceValue());

        if (latestMarketData != null) {
            BigDecimal cleanPrice = latestMarketData.getCleanPrice();
            bondViewDTO.setCleanPrice(cleanPrice);

            // Compute accrued interest dynamically
            LocalDate settlementDate = LocalDate.now();
            BigDecimal accruedInterest = bondProcessingService.computeAccruedInterest(bond, settlementDate);
            bondViewDTO.setAccruedInterest(accruedInterest);

            // Compute dirty price as clean price + accrued interest
            BigDecimal dirtyPrice = cleanPrice != null ? cleanPrice.add(accruedInterest) : null;
            bondViewDTO.setDirtyPrice(dirtyPrice);

            // Compute current yield: (faceValue * couponRate) / dirtyPrice
            BigDecimal currentYield = null;
            if (dirtyPrice != null && dirtyPrice.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal annualCoupon = bond.getCouponRate().multiply(bond.getFaceValue());
                currentYield = annualCoupon.divide(dirtyPrice, 6, RoundingMode.HALF_UP);
            }
            bondViewDTO.setCurrentYield(currentYield);

            // Determine if discount or premium bond
            if (cleanPrice != null && bond.getFaceValue() != null) {
                bondViewDTO.setDiscountBond(cleanPrice.compareTo(bond.getFaceValue()) < 0);
                bondViewDTO.setPremiumBond(cleanPrice.compareTo(bond.getFaceValue()) > 0);
            }
        }

        return bondViewDTO;
    }
}
