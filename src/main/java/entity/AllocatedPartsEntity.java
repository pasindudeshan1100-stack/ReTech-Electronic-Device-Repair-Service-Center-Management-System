package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "allocatedParts")
public class AllocatedPartsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  Integer allocatedPartsId;
    private  Integer allocationId;
    private String repairId;
    private String partId;
    private String partName;
    private  Integer quantity;
    private  Double unitPrice;
    private Double total;

    public AllocatedPartsEntity() {
    }

    public Integer getAllocatedPartsId() {
        return allocatedPartsId;
    }

    public void setAllocatedPartsId(Integer allocatedPartsId) {
        this.allocatedPartsId = allocatedPartsId;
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

    public String getPartId() {
        return partId;
    }

    public void setPartId(String partId) {
        this.partId = partId;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public AllocatedPartsEntity(Integer allocatedPartsId, Integer allocationId, String repairId, String partId, String partName, Integer quantity, Double unitPrice, Double total) {
        this.allocatedPartsId = allocatedPartsId;
        this.allocationId = allocationId;
        this.repairId = repairId;
        this.partId = partId;
        this.partName = partName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = total;
    }
}
