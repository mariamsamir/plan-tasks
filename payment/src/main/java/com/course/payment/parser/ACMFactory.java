package com.course.payment.parser;

public class ACMFactory implements SettlementParserFactory {
    @Override
    public SettlementParser createParser() {
        return new ACMSettlementParser();
    }
}
