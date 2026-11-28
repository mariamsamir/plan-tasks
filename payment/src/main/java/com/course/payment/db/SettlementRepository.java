package com.course.payment.db;


public interface SettlementRepository {
    void save(SettlementEntity settlement);

    boolean existsByReferenceAndProvider(SettlementEntity settlement);
}
