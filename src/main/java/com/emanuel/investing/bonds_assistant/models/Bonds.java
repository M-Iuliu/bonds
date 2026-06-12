package com.emanuel.investing.bonds_assistant.models;

import com.emanuel.investing.bonds_assistant.constants.BondType;
import com.emanuel.investing.bonds_assistant.constants.CreditRating;
import com.emanuel.investing.bonds_assistant.constants.DayCountConvention;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Month;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Bonds extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bond_id")
    private Long bondId;

    @Column(name = "bond_name")
    private String bondName;

    @Enumerated(EnumType.STRING)
    @Column(name = "bond_type", nullable = false)
    private BondType bondType;

    @Column(nullable = false)
    private String issuer;

    @Enumerated(EnumType.STRING)
    @Column(name = "credit_rating", nullable = false)
    private CreditRating creditRating;

    @Column(nullable = false)
    private String currency;

    @Column(name = "coupon_rate", nullable = false)
    private BigDecimal couponRate;

    @Column(name = "face_value")
    private BigDecimal faceValue;

    @Column(name = "issue_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date issueDate;

    @Column(name = "maturity_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date maturityDate;

    // Flexible coupon schedule
    @Column(name = "coupon_frequency", nullable = false)
    private Integer couponFrequency;

    @Column(name = "coupon_day_of_month")
    private Integer couponDayOfMonth;

    @Enumerated(EnumType.STRING)
    @Column(name = "coupon_month")
    private Month couponMonth;

    @Enumerated(EnumType.STRING)
    @Column(name = "day_count_convention", nullable = false)
    private DayCountConvention dayCountConvention;

}
