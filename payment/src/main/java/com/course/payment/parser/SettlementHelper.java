package com.course.payment.parser;

import com.course.payment.exception.InvalidSettlementException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SettlementHelper {

    public static BigDecimal getSettlementAmount(String amountStr) {
        try {
            BigDecimal amount = new BigDecimal(amountStr);

            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new InvalidSettlementException("Invalid settlement amount");
            }
            return amount;
        } catch (Exception ex) {
            throw new InvalidSettlementException("Invalid settlement amount");
        }

    }

    public static LocalDate getSettlementDate(String dateStr, DateTimeFormatter formatter) {
        try {

            return LocalDate.parse(dateStr, formatter);
        } catch (Exception ex) {
            throw new InvalidSettlementException("Invalid settlement date, format should be yyyyMMdd");
        }
    }
}
