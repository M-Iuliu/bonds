package com.emanuel.investing.bonds_assistant.services;

import com.emanuel.investing.bonds_assistant.aspects.annotations.Create;
import com.emanuel.investing.bonds_assistant.aspects.annotations.Delete;
import com.emanuel.investing.bonds_assistant.aspects.annotations.Update;
import com.emanuel.investing.bonds_assistant.dtos.BondDTO;
import com.emanuel.investing.bonds_assistant.dtos.BondViewDTO;
import com.emanuel.investing.bonds_assistant.exceptions.BondsError;
import com.emanuel.investing.bonds_assistant.exceptions.BondsException;
import lombok.AllArgsConstructor;
import com.emanuel.investing.bonds_assistant.mappers.BondsMapperService;
import com.emanuel.investing.bonds_assistant.models.BondsPrices;
import com.emanuel.investing.bonds_assistant.models.Bonds;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.emanuel.investing.bonds_assistant.repositories.BondsPricesRepo;
import com.emanuel.investing.bonds_assistant.repositories.BondsRepo;
import com.emanuel.investing.bonds_assistant.validators.BondValidator;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BondsServiceImplementation implements IBondsService {

    private final BondsMapperService mapperService;
    private final BondsRepo bondRepository;
    private final BondsPricesRepo bondPricesRepository;
    private final BondProcessingService bondsProcessingService;

    @Create
    @Transactional
    @Override
    public void createBond(BondDTO bondDTO) {
        // Validate bond data
        BondValidator.validate(bondDTO);

        // Check for bond
        bondRepository.findByBondNameAndCouponRate(bondDTO.getBondName(), bondDTO.getCouponRate())
                .ifPresent(b -> {
                    throw new BondsException(BondsError.BOND_ALREADY_EXISTS);
                });

        // Step 1: Map DTO to Bond entity
        Bonds newBond = mapperService.mapToBonds(bondDTO);

        // Step 2: Save the Bond entity to DB
        saveBondEntity(newBond);

        // Step 3: Map DTO to BondPrices entity
        BondsPrices newBondPrices = mapperService.mapToBondsPrices(bondDTO);

        // Step 4: Set the Bond entity to BondPrices
        newBondPrices.setBond(newBond);

        // Step 5: Save the BondPrices entity to DB
        bondPricesRepository.save(newBondPrices);
    }

    @Transactional(readOnly = true)
    @Override
    public BondViewDTO getBond(String bondName) {
        // Retrieve the bond by business code (bondName)
        Bonds existingBond = bondRepository.findByBondName(bondName)
                .orElseThrow(() -> new BondsException(BondsError.BOND_NOT_FOUND));

        // Retrieve latest market data
        BondsPrices latestMarketData = bondPricesRepository.findTopByBondOrderByPriceIdDesc(existingBond).orElse(null);

        // Map entity + latest market data to BondViewDTO with computations
        return mapperService.mapToBondViewDTO(existingBond, latestMarketData);
    }

    @Transactional(readOnly = true)
    @Override
    public List<BondViewDTO> getAllBonds() {
        // Retrieve all bonds from DB
        return bondRepository.findAll().stream().map(bond -> {
            BondsPrices latestMarketData = bondPricesRepository.findTopByBondOrderByPriceIdDesc(bond).orElse(null);
            return mapperService.mapToBondViewDTO(bond, latestMarketData);
        }).collect(Collectors.toList());
    }

    @Update
    @Transactional
    @Override
    public void updateBond(String bondName, BondDTO bondDTO) {
        // Validate bond data
        BondValidator.validate(bondDTO);

        // Retrieve the bond by business code (bondName)
        Bonds existingBond = bondRepository.findByBondName(bondName)
                .orElseThrow(() -> new BondsException(BondsError.BOND_NOT_FOUND));

        // Update bond fields from DTO
        mapperService.mapToExistingBond(existingBond, bondDTO);

        // Save the updated bond
        bondRepository.save(existingBond);
    }

    @Update
    @Transactional

    @Override
    public void patchBondPrice(String bondName, BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BondsException(BondsError.INVALID_PRICE);
        }

        // Retrieve the bond by business code (bondName)
        Bonds existingBond = bondRepository.findByBondName(bondName)
                .orElseThrow(() -> new BondsException(BondsError.BOND_NOT_FOUND));

        // Calculate YTM based on clean price
        BigDecimal yieldToMaturity = bondsProcessingService.calculateYieldToMaturity(existingBond, price);

        // Create new BondPrices record
        BondsPrices bondPrices = new BondsPrices();
        bondPrices.setBond(existingBond);
        bondPrices.setCleanPrice(price);
        bondPrices.setYieldToMaturity(yieldToMaturity);

        // Save the new BondPrices record
        bondPricesRepository.save(bondPrices);
    }

    @Delete
    @Transactional
    @Override
    public void deleteBond(String bondName) {
        // Retrieve the bond by business code (bondName)
        Bonds existingBond = bondRepository.findByBondName(bondName)
                .orElseThrow(() -> new BondsException(BondsError.BOND_NOT_FOUND));

        // Perform soft delete
        existingBond.setActive(false);
        existingBond.setDeletedAt(java.time.LocalDateTime.now());
        existingBond.setDeletedBy("system");

        // Save the updated bond
        bondRepository.save(existingBond);
    }

    //Helper methods required by the auditing aspect - required: non-private
    public void saveBondEntity(Bonds bond) {
        bondRepository.save(bond);
    }


}
