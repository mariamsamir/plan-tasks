package com.course.payment.domain;

import com.course.payment.db.SettlementEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Settlement(String reference, LocalDate date, BigDecimal amount) {

    public SettlementEntity toEntity(String clientId, String providerId) {
        return new SettlementEntity(
                clientId,
                providerId,
                this.reference,
                this.date,
                this.amount);
    }
}