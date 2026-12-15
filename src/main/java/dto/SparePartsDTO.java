
package dto;

public class SparePartsDTO {

    private String partId;
    private String partName;
    private String category;
    private String compatibleDevice;
    private Double unitPrice;
    private Integer stockQuantity;
    private Integer minimumStockLevel;
    private String stockStatus;


    public SparePartsDTO() {
    }

    public String getStockStatus() {

        if (stockQuantity == null || minimumStockLevel == null) {
            return "Unknown";
        }

        if (stockQuantity == 0) {
            return "Out of Stock";
        } else if (stockQuantity <= minimumStockLevel) {
            return "Low Stock";
        } else {
            return "In Stock";
        }
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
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

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Integer getMinimumStockLevel() {
        return minimumStockLevel;
    }

    public void setMinimumStockLevel(Integer minimumStockLevel) {
        this.minimumStockLevel = minimumStockLevel;
    }


    public SparePartsDTO(String partId, String partName,
                         String category, String compatibleDevice,
                         Double unitPrice, Integer stockQuantity,
                         Integer minimumStockLevel) {

        this.partId = partId;
        this.partName = partName;
        this.category = category;
        this.compatibleDevice = compatibleDevice;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.minimumStockLevel = minimumStockLevel;
    }
}
