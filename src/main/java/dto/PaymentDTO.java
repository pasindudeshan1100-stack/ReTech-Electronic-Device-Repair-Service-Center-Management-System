
package dto;

import java.time.LocalDate;

public class PaymentDTO {

    private String invoiceId;
    private String repairId;
    private LocalDate invoiceDate;
    private Double fullPayment;
    private Double amountPaid;
    private Double change;
    private String paymentMethod;

    public PaymentDTO() {
    }

    public PaymentDTO(String invoiceId, String repairId,
                      LocalDate invoiceDate, Double fullPayment,
                      Double amountPaid, Double change,
                      String paymentMethod) {

        this.invoiceId = invoiceId;
        this.repairId = repairId;
        this.invoiceDate = invoiceDate;
        this.fullPayment = fullPayment;
        this.amountPaid = amountPaid;
        this.change = change;
        this.paymentMethod = paymentMethod;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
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
        return change;
    }

    public void setChange(Double change) {
        this.change = change;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
