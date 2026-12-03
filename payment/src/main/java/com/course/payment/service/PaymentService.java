package com.course.payment.service;

import com.course.payment.db.SettlementRepository;
import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidProviderException;
import com.course.payment.parser.Provider;
import com.course.payment.parser.SettlementParser;
import com.course.payment.parser.SettlementParserFactory;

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
    private final Provider provider;

    public PaymentService(Provider provider, SettlementRepository repository) throws InvalidProviderException {
        if(provider == null){
            throw new InvalidProviderException("Provider cannot be null");
        }
        this.provider = provider;
        this.parser = SettlementParserFactory.createParser(provider.name());
        this.repository = repository;
    }

    public void saveInstructorSettlements(Stream<String> settlementData, String clientId) {

        Stream<Settlement> settlements = parser.parse(settlementData);

        settlements
                .map(settlement -> settlement.toEntity(
                        clientId,
                        provider
                ))
                .forEach(repository::save);
    }

}
