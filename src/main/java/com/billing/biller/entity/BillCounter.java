package com.billing.biller.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "bill_counters",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_shop_year",
            columnNames = {"shop_id", "year"}
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillCounter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_id", nullable = false)
    private Shop shop;

    @Column(nullable = false)
    private Integer year;

    @Column(name = "last_number", nullable = false)
    @Builder.Default
    private Long lastNumber = 0L;
}
