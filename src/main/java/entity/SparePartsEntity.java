package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "spareParts")
public class SparePartsEntity {
    @Id
    private String partId;
    private  String partName;
    private String category;
    private  String compatibleDevice;
    private  String unitPrice;
    private String stockQuantity;
    private String minimumStockLevel;

    public SparePartsEntity() {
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCompatibleDevice() {
        return compatibleDevice;
    }

    public void setCompatibleDevice(String compatibleDevice) {
        this.compatibleDevice = compatibleDevice;
    }

    public String getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(String stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getMinimumStockLevel() {
        return minimumStockLevel;
    }

    public void setMinimumStockLevel(String minimumStockLevel) {
        this.minimumStockLevel = minimumStockLevel;
    }

    public SparePartsEntity(String partId, String partName, String category, String compatibleDevice, String unitPrice, String stockQuantity, String minimumStockLevel) {
        this.partId = partId;
        this.partName = partName;
        this.category = category;
        this.compatibleDevice = compatibleDevice;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.minimumStockLevel = minimumStockLevel;
    }
}
