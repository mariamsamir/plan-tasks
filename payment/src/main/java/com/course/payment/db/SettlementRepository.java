package com.course.payment.db;


import java.util.List;
import java.util.Optional;

public interface SettlementRepository {
    void save(SettlementEntity settlement);

    boolean existsByReferenceAndProvider(SettlementEntity settlement);

    List<SettlementEntity> findAll();

    Optional<SettlementEntity> findByReference(String reference);
}
