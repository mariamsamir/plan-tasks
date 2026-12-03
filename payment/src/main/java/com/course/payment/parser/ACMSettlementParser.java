package com.course.payment.parser;

import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidSettlementException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.stream.Stream;

/**
 * ACM Provide data splitter is #
 * The splitter between date, amount and reference
 * ex. 20260423#65.82#1162685631187
 * date: 2026-04-23, amount: 65.82, reference: 1162685631187
 */
public class ACMSettlementParser implements SettlementParser {
    @Override
    public Stream<Settlement> parse(Stream<String> settlementsData) throws InvalidSettlementException {
        return settlementsData
                .filter(s -> !s.isBlank())
                .map(line -> buildSettlement(line.trim().split("#")));
    }

    private Settlement buildSettlement(String[] dataList) throws InvalidSettlementException {
        if (dataList.length != 3) {
            throw new InvalidSettlementException("Invalid settlement data, required settlement pattern is date#amount#referenece");
        }
        String reference = dataList[2];

        LocalDate date = SettlementHelper.getSettlementDate(dataList[0], formatter);
        BigDecimal amount = SettlementHelper.getSettlementAmount(dataList[1].replace(",", "."));

        return new Settlement(reference, date, amount);
    }
}
