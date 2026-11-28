package com.course.payment.parser;

import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidSettlementException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;
/**
 * ACM Provide data splitter is #
 * The splitter between date, amount and reference
 * ex. 20260423#65.82#1162685631187
 * date: 2026-04-23, amount: 65.82, reference: 1162685631187
 */
public class ACMSettlementParser implements SettlementParser {
    @Override
    public Stream<Settlement> parse(String settlementsData)  throws InvalidSettlementException{
        List<String> data = List.of(settlementsData.split("\\n"));

        return data.stream().map(this::buildSettlement);
    }

    private Settlement buildSettlement(String data)  throws InvalidSettlementException{
        try {
            String[] dataList = data.trim().split("[#+]+");
            if(dataList.length != 3){
                throw new InvalidSettlementException("Invalid settlement data, missing data");
            }

            LocalDate date =  LocalDate.parse(dataList[0], formatter);

            BigDecimal amount = new BigDecimal(dataList[1].replace(",", "."));
            amount = amount.setScale(2, RoundingMode.HALF_UP);

            String reference = dataList[2];

            return new Settlement(reference, date, amount);
        } catch (Exception ex) {
            throw new InvalidSettlementException("Invalid settlement data");
        }
    }
}
