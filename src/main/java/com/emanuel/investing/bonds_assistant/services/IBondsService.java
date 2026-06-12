package com.emanuel.investing.bonds_assistant.services;

import com.emanuel.investing.bonds_assistant.dtos.BondDTO;
import com.emanuel.investing.bonds_assistant.dtos.BondViewDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IBondsService {

    void createBond(BondDTO bond);
    BondViewDTO getBond(String bondName);
    List<BondViewDTO> getAllBonds();
    void updateBond(String bondName, BondDTO bondDTO);
    void patchBondPrice(String bondName, BigDecimal price);
    void deleteBond(String bondName); // soft delete

}
