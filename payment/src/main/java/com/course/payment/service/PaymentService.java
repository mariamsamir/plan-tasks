package com.course.payment.service;

import com.course.payment.db.SettlementRepository;
import com.course.payment.domain.Settlement;
import com.course.payment.exception.SettlementNotFoundException;
import com.course.payment.parser.Provider;
import com.course.payment.parser.SettlementParser;


import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * This will receive the instructor's settlements
 * then it will
 *     ** Parse the settlements list according to provider type
 *     ** Save the settlements
 */
public class PaymentService {


    private final SettlementParser parser;
    private final SettlementRepository repository;

    public PaymentService(SettlementParser parser, SettlementRepository repository) {
        this.parser = parser;
        this.repository = repository;
    }

    public void saveInstructorSettlements(Stream<String> settlementData, String clientId, Provider providerId) {

        Stream<Settlement> settlements = parser.parse(settlementData);

        settlements
                .map(settlement -> settlement.toEntity(
                        clientId,
                        providerId
                ))
                .forEach(repository::save);
    }

    public List<Settlement> findAll() {
        return repository.findAll().stream().map(entity ->
                new Settlement(entity.getReference(), entity.getDate(),entity.getAmount())).collect(Collectors.toList());
    }

    public Settlement findByReference(String reference) throws SettlementNotFoundException {
        return repository.findByReference(reference)
                .map(entity ->
                        new Settlement(entity.getReference(), entity.getDate(),entity.getAmount()))
                .orElseThrow( () -> new SettlementNotFoundException("Settlement is not found by reference: " + reference));
    }
}
