package com.emanuel.investing.bonds_assistant.repositories;

import com.emanuel.investing.bonds_assistant.models.Bonds;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface BondsRepo extends JpaRepository<Bonds, Long> {
    Optional<Bonds> findByBondNameAndCouponRate(String bondName, BigDecimal couponRate);

    Optional<Bonds> findByBondName(String bondName);
}
