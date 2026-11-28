package com.course.payment.db;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Save Settlements to Collections for Testing
 */
public class SettlementRepositoryCollectionImp implements SettlementRepository {

    private final List<SettlementEntity> settlementEntityList = new ArrayList<>();
    @Override
    public void save(SettlementEntity settlement) {
        if(!existsByReferenceAndProvider(settlement)) {
            settlement.setId(UUID.randomUUID());
            System.out.println(settlement);
            settlementEntityList.add(settlement);
        }
    }

    @Override
    public boolean existsByReferenceAndProvider(SettlementEntity settlement) {
        return settlementEntityList.stream().
                anyMatch(s -> s.getReference().equals(settlement.getReference()) &&
                                        s.getProviderId().equals(settlement.getProviderId()));
    }
}
