package Service;

import dto.AllocatedPartsDTO;
import dto.RepairAllocationDTO;
import dto.RepairDTO;
import dto.SparePartsDTO;
import entity.AllocatedPartsEntity;

import java.util.List;

public interface RepairPartsAllocationService {
    RepairDTO searchRepairDetails(String repairId);
    List<String> getRepairId();
    SparePartsDTO searchPartsDetails(String partId);
    List<String> getSparePartId();
    boolean reducestock(String partId,int usedQuantity);
    boolean addAllocatedParts(AllocatedPartsDTO allocatedPartsDTO);
    List<AllocatedPartsDTO> getAllocatedPartsDetails();
    Double getGrandTotal(String repairId);
    boolean saveAllocation(RepairAllocationDTO repairAllocationDTO);


}
