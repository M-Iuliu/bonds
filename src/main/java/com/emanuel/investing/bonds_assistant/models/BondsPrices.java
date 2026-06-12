package com.emanuel.investing.bonds_assistant.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BondsPrices extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "price_id")
    private Long priceId;

    @ManyToOne
    @JoinColumn(name = "bond_name", referencedColumnName = "bond_name", nullable = false)
    private Bonds bond;

    @Column(name = "clean_price")
    private BigDecimal cleanPrice;

    @Column(name = "yield_to_maturity")
    private BigDecimal yieldToMaturity;

}
