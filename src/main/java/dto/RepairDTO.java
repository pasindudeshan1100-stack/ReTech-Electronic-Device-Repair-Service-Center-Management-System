package dto;

import java.time.LocalDate;

public class RepairDTO {
    private String RepairId;
    private LocalDate receivedDate;
    private String customerName;
    private String deviceType;
    private String brand;
    private  String model;
    private String serialNumber;
    private String initialStatus;
    private String reportedFault;
    private String technician;
    private LocalDate estimatedCompletionDate;
    private Double seviceCharge;

    public RepairDTO(String repairId, LocalDate receivedDate, String customerName, String deviceType, String brand, String model, String serialNumber,String initialStatus, String reportedFault, String technician, LocalDate estimatedCompletionDate, Double seviceCharge) {
        this.RepairId = repairId;
        this.receivedDate = receivedDate;
        this.customerName = customerName;
        this.deviceType = deviceType;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.initialStatus=initialStatus;
        this.reportedFault = reportedFault;
        this.technician = technician;
        this.estimatedCompletionDate = estimatedCompletionDate;
        this.seviceCharge = seviceCharge;
    }

    public RepairDTO() {
    }

    public String getRepairId() {
        return RepairId;
    }

    public void setRepairId(String repairId) {
        RepairId = repairId;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public String getInitialStatus() {
        return initialStatus;
    }

    public void setInitialStatus(String initialStatus) {
        this.initialStatus = initialStatus;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getReportedFault() {
        return reportedFault;
    }

    public void setReportedFault(String reportedFault) {
        this.reportedFault = reportedFault;
    }

    public String getTechnician() {
        return technician;
    }

    public void setTechnician(String technician) {
        this.technician = technician;
    }

    public LocalDate getEstimatedCompletionDate() {
        return estimatedCompletionDate;
    }

    public void setEstimatedCompletionDate(LocalDate estimatedCompletionDate) {
        this.estimatedCompletionDate = estimatedCompletionDate;
    }

    public Double getSeviceCharge() {
        return seviceCharge;
    }

    public void setSeviceCharge(Double seviceCharge) {
        this.seviceCharge = seviceCharge;
    }
}
