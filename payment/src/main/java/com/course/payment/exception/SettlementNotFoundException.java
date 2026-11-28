package com.course.payment.exception;

public class SettlementNotFoundException extends IllegalArgumentException {
    public SettlementNotFoundException(String message){
        super(message);
    }
}
