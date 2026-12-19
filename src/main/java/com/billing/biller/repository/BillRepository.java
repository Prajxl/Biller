package com.billing.biller.repository;


import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.billing.biller.entity.Bill;

public interface BillRepository extends JpaRepository<Bill, Long>{
	Optional<Bill> findByBillNumber(String billNumber);
	Optional<Bill> findByBillNumberAndShopId(String billNumber , Long shopId);
	Page<Bill> findByShopId(Long shopId , Pageable pageable);
	

}
