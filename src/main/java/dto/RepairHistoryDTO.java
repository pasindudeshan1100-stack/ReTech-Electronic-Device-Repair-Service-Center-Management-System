package dto;

import java.time.LocalDate;

public class RepairHistoryDTO {

    private String repairId;
    private String device;
    private String customer;
    private LocalDate receivedDate;
    private LocalDate completedDate;
    private String finalStatus;
    private Double invoiceTotal;

    private String technician;
    private String reportedFault;
    private String diagnosis;

    public RepairHistoryDTO() {
    }

    public RepairHistoryDTO(String repairId, String device, String customer, LocalDate receivedDate, LocalDate completedDate, String finalStatus, Double invoiceTotal, String technician, String reportedFault, String diagnosis) {
        this.repairId = repairId;
        this.device = device;
        this.customer = customer;
        this.receivedDate = receivedDate;
        this.completedDate = completedDate;
        this.finalStatus = finalStatus;
        this.invoiceTotal = invoiceTotal;
        this.technician = technician;
        this.reportedFault = reportedFault;
        this.diagnosis = diagnosis;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(LocalDate completedDate) {
        this.completedDate = completedDate;
    }

    public String getFinalStatus() {
        return finalStatus;
    }

    public void setFinalStatus(String finalStatus) {
        this.finalStatus = finalStatus;
    }

    public Double getInvoiceTotal() {
        return invoiceTotal;
    }

    public void setInvoiceTotal(Double invoiceTotal) {
        this.invoiceTotal = invoiceTotal;
    }

    public String getTechnician() {
        return technician;
    }

    public void setTechnician(String technician) {
        this.technician = technician;
    }

    public String getReportedFault() {
        return reportedFault;
    }

    public void setReportedFault(String reportedFault) {
        this.reportedFault = reportedFault;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
}
