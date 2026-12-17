package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "payment")
public class PaymentEntity {
    @Id
    private String invoiceId;
    private LocalDate invoiceDate;
    private Double fullPayment;
    private Double amountPaid;
    private Double changeAmount;
    private  String paymentMethod;
    private String repairId;

    public PaymentEntity() {
    }

    public PaymentEntity(String invoiceId, LocalDate invoiceDate, Double fullPayment, Double amountPaid, Double changeAmount, String paymentMethod,String repairId) {
        this.invoiceId = invoiceId;
        this.invoiceDate = invoiceDate;
        this.fullPayment = fullPayment;
        this.amountPaid = amountPaid;
        this.changeAmount=changeAmount;
        this.paymentMethod = paymentMethod;
        this.repairId=repairId;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Double getFullPayment() {
        return fullPayment;
    }

    public void setFullPayment(Double fullPayment) {
        this.fullPayment = fullPayment;
    }

    public Double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(Double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public Double getChange() {
        return changeAmount;
    }

    public void setChange(Double change) {
        this.changeAmount=change;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Double getChangeAmount() {
        return changeAmount;
    }

    public void setChangeAmount(Double changeAmount) {
        this.changeAmount = changeAmount;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }
}
