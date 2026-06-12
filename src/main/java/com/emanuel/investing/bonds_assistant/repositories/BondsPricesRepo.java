package com.emanuel.investing.bonds_assistant.repositories;

import com.emanuel.investing.bonds_assistant.models.Bonds;
import com.emanuel.investing.bonds_assistant.models.BondsPrices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BondsPricesRepo extends JpaRepository<BondsPrices, Long> {

    Optional<BondsPrices> findTopByBondOrderByPriceIdDesc(Bonds bond);

}
