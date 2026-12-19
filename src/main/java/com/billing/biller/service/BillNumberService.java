package com.billing.biller.service;

import java.time.Year;

import org.springframework.stereotype.Service;

import com.billing.biller.entity.BillCounter;
import com.billing.biller.entity.Shop;
import com.billing.biller.repository.BillCounterRepository;
import com.billing.biller.repository.ShopRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BillNumberService {

    private final BillCounterRepository billCounterRepository;
    private final ShopRepository shopRepository;

    @Transactional
    public String generateBillNumber(Long shopId) {

        // 1. Lock the shop row
        Shop shop = shopRepository.findByIdForUpdate(shopId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Shop not found"));

        // 2. Get current year
        int currentYear = Year.now().getValue();

        // 3. Find existing counter
        BillCounter counter = billCounterRepository
                .findByShopIdAndYear(shopId, currentYear)
                .orElseGet(() -> BillCounter.builder()
                        .shop(shop)
                        .year(currentYear)
                        .lastNumber(0L)
                        .build());

        // 4. Increment counter
        counter.setLastNumber(counter.getLastNumber() + 1);

        // 5. Save counter
        billCounterRepository.save(counter);

        // 6. Generate formatted bill number
        return String.format(
                "%s-%d-%05d",
                shop.getPrefixCode(),
                currentYear,
                counter.getLastNumber()
        );
    }
}
