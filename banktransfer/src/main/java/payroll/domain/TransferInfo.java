package payroll.domain;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class TransferInfo {

    @XmlElement(name = "Reference")
    private String reference;

    @XmlElement(name = "Date")
    private String date;

    @XmlElement(name = "Amount")
    private BigDecimal amount;

    @XmlElement(name = "Currency")
    private String currency;

    public TransferInfo(String reference, String date, BigDecimal amount, String currency) {
        this.reference = reference;
        this.date = date;
        this.amount = amount;
        this.currency = currency;
    }

    public String getReference() {
        return reference;
    }

    public String getDate() {
        return date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

}
