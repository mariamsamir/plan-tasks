package payroll.domain;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.time.OffsetDateTime;
import java.util.List;

import payroll.exception.InvalidTransferDataException;


public class PaymentInstructionBuilder {
    private List<String> notes;
    private String paymentType;
    private String chargeDetails;
    private TransferInfo transferInfo;

    private static final String DEFAULT_PAYMENT_TYPE = "99";
    private static final String DEFAULT_CHARGE_DETAILS = "SHA";
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ssX");

    protected PaymentInstructionBuilder() {
    }

    public PaymentInstructionBuilder notes(List<String> notes) {
        if(notes != null && !notes.isEmpty()) this.notes = notes;
        return this;
    }

    public PaymentInstructionBuilder paymentType(String paymentType) {
        if(!DEFAULT_PAYMENT_TYPE.equals(paymentType)) this.paymentType = paymentType;
        return this;
    }

    public PaymentInstructionBuilder chargeDetails(String chargeDetails) {
        if(!DEFAULT_CHARGE_DETAILS.equals(chargeDetails)) this.chargeDetails = chargeDetails;
        return this;
    }

    public PaymentInstructionBuilder transferInfo(String reference, OffsetDateTime date, BigDecimal amount, String currency) throws InvalidTransferDataException {
        if(reference == null || reference.isEmpty()) throw new InvalidTransferDataException("Reference cannot be null or empty");
        if(date == null) throw new InvalidTransferDataException("Date cannot be null");
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 || amount.scale() > 2) throw new InvalidTransferDataException("Amount cannot be null or zero or negative or have more than 2 decimal places");
        if(currency == null || currency.isEmpty()) throw new InvalidTransferDataException("Currency cannot be null or empty");
        this.transferInfo = new TransferInfo(reference, dateFormatter.format(date), amount, currency);
        return this;
    }

    public PaymentInstruction build() {
        return new PaymentInstruction(this.notes, this.paymentType, this.chargeDetails, this.transferInfo);
    }
}

