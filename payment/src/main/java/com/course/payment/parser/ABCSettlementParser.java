package com.course.payment.parser;


import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidSettlementException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.stream.Stream;

/**
 * ABC Provide data splitter is //
 * The splitter between amount and reference
 * ex. 2026042365.82//1162685631187
 * date: 2026-04-23, amount: 65.82, reference: 1162685631187
 */
public class ABCSettlementParser implements SettlementParser {
    @Override
    public Stream<Settlement> parse(Stream<String> settlementsData) throws InvalidSettlementException {


        return settlementsData
                .filter(s -> !s.isBlank())
                .map(line -> buildSettlement(line.trim().split("//")));
    }

    private Settlement buildSettlement(String[] dataList) throws InvalidSettlementException {

        if (dataList.length != 2) {
            throw new InvalidSettlementException("Invalid settlement data, required settlement pattern is dateamount//reference");
        }
        LocalDate date;
        BigDecimal amount;
        String reference = dataList[1];


        try {
            date = LocalDate.parse(dataList[0].substring(0, 8), formatter);
        } catch (Exception ex) {
            throw new InvalidSettlementException("Invalid settlement date, format should be yyyyMMdd");
        }
        try {
            amount = new BigDecimal(dataList[0].substring(8).replace(",", "."));
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);

        } catch (Exception ex) {
            throw new InvalidSettlementException("Invalid settlement amount");
        }

        return new Settlement(reference, date, amount);

    }
}
