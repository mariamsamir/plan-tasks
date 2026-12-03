package com.course.payment.domain;

import com.course.payment.db.SettlementEntity;
import com.course.payment.parser.Provider;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Settlement(String reference, LocalDate date, BigDecimal amount) {

    public SettlementEntity toEntity(String clientId, Provider providerId) {
        return new SettlementEntity(
                clientId,
                providerId,
                this.reference,
                this.date,
                this.amount);
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Settlement that = (Settlement) o;
        return date.isEqual(that.date) && reference.equals(that.reference) && amount.compareTo(that.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(reference, date, amount);
    }
}