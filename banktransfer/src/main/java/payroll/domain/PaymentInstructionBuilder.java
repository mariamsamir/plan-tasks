package payroll.domain;

import java.util.List;

public class PaymentInstructionBuilder {
    private List<String> notes;
    private String paymentType;
    private String chargeDetails;
    private PaymentInstruction.TransferInfo transferInfo;


    PaymentInstructionBuilder() {
    }

    public PaymentInstructionBuilder notes(List<String> notes) {
        this.notes = notes;
        return this;
    }

    public PaymentInstructionBuilder paymentType(String paymentType) {
        this.paymentType = paymentType;
        return this;
    }

    public PaymentInstructionBuilder chargeDetails(String chargeDetails) {
        this.chargeDetails = chargeDetails;
        return this;
    }

    public PaymentInstructionBuilder transferInfo(PaymentInstruction.TransferInfo transferInfo) {
        this.transferInfo = transferInfo;
        return this;
    }

    public PaymentInstruction build() {
        return new PaymentInstruction(this.notes, this.paymentType, this.chargeDetails, this.transferInfo);
    }
}

