package payroll.domain;

import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PaymentInstruction")
@XmlAccessorType(XmlAccessType.FIELD)
public class PaymentInstruction {

    @XmlElementWrapper(name = "Notes")
    @XmlElement(name = "Note")
    private List<String> notes;

    @XmlElement(name = "PaymentType")
    private String paymentType;

    @XmlElement(name = "ChargeDetails")
    private String chargeDetails;

    @XmlElement(name = "TransferInfo")
    private TransferInfo transferInfo;

    protected PaymentInstruction() {
    }

    protected PaymentInstruction(List<String> notes, String paymentType, String chargeDetails, TransferInfo transferInfo) {
        this.notes = notes;
        this.paymentType = paymentType;
        this.chargeDetails = chargeDetails;
        this.transferInfo = transferInfo;
    }

    public static PaymentInstructionBuilder builder() {
        return new PaymentInstructionBuilder();
    }

    protected List<String> getNotes() {
        return notes;
    }

    protected String getPaymentType() {
        return paymentType;
    }

    protected String getChargeDetails() {
        return chargeDetails;
    }

    protected TransferInfo getTransferInfo() {
        return transferInfo;
    }

    protected void setNotes(List<String> notes) {
        this.notes = notes;
    }

    protected void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    protected void setChargeDetails(String chargeDetails) {
        this.chargeDetails = chargeDetails;
    }

    protected void setTransferInfo(TransferInfo transferInfo) {
        this.transferInfo = transferInfo;
    }

}
