package payroll.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PaymentInstruction {

    private List<String> notes;
    private String paymentType;
    private String chargeDetails;
    private TransferInfo transferInfo;

    PaymentInstruction(List<String> notes, String paymentType, String chargeDetails, TransferInfo transferInfo) {
        this.notes = notes;
        this.paymentType = paymentType;
        this.chargeDetails = chargeDetails;
        this.transferInfo = transferInfo;
    }

    public PaymentInstructionBuilder builder() {
        return new PaymentInstructionBuilder();
    }


    public class TransferInfo {
        private String reference;
        private LocalDate date;
        private BigDecimal amount;
        private String currency;
    }

    public List<String> getNotes() {
        return notes;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public String getChargeDetails() {
        return chargeDetails;
    }

    public TransferInfo getTransferInfo() {
        return transferInfo;
    }
}
