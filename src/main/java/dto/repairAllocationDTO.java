package dto;

import java.time.LocalDate;

public class repairAllocationDTO {

    private  Integer allocationId;
    private  String repairId;
    private Double grandTotal;
    private LocalDate allocatedDate;

    public repairAllocationDTO() {
    }

    public Integer getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(Integer allocationId) {
        this.allocationId = allocationId;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public Double getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(Double grandTotal) {
        this.grandTotal = grandTotal;
    }

    public LocalDate getAllocatedDate() {
        return allocatedDate;
    }

    public void setAllocatedDate(LocalDate allocatedDate) {
        this.allocatedDate = allocatedDate;
    }

    public repairAllocationDTO(Integer allocationId, String repairId, Double grandTotal, LocalDate allocatedDate) {
        this.allocationId = allocationId;
        this.repairId = repairId;
        this.grandTotal = grandTotal;
        this.allocatedDate = allocatedDate;
    }
}
