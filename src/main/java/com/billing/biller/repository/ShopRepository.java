package com.billing.biller.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.billing.biller.entity.Shop;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long>{
	boolean existsByEmail(String email);
	boolean existsByPrefixCode(String prefixCode);
	Optional<Shop> findByEmail(String email);
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT s FROM Shop s where s.id=:shopId")
	Optional<Shop> findByIdForUpdate(@Param("shopId") Long shopId);
}
