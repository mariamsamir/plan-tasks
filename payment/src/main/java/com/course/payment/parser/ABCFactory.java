package com.course.payment.parser;

public class ABCFactory implements SettlementParserFactory {
    @Override
    public SettlementParser createParser() {
        return new ABCSettlementParser();
    }
}
