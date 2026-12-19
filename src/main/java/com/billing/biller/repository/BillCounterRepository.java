package com.billing.biller.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.billing.biller.entity.BillCounter;

public interface BillCounterRepository
        extends JpaRepository<BillCounter, Long> {

    Optional<BillCounter> findByShopIdAndYear(
            Long shopId,
            Integer year
    );
}
