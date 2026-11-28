package com.course.payment.db;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class SettlementEntity {
    private UUID id;
    private String instructorId;
    private String providerId;
    private String reference;
    private LocalDate date;
    private BigDecimal amount;

    public SettlementEntity(String instructorId, String providerId, String reference, LocalDate date, BigDecimal amount) {
        this.instructorId = instructorId;
        this.providerId = providerId;
        this.reference = reference;
        this.date = date;
        this.amount = amount;
    }
}
