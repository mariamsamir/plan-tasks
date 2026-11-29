package com.course.payment.parser;

import com.course.payment.exception.InvalidProviderException;


public class SettlementParserFactory {

    public static SettlementParser createParser(String provider) throws InvalidProviderException {
        Provider parsedProvider;
        try {
            parsedProvider = Provider.valueOf(provider.toUpperCase());
        } catch (Exception ex) {
            throw new InvalidProviderException("Invalid provider " + provider);
        }
        return switch (parsedProvider) {
            case ACM -> new ACMSettlementParser();
            case ABC -> new ABCSettlementParser();
        };

    }
}
