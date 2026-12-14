package Service;

import dto.RepairDTO;
import dto.SparePartsDTO;

import java.util.List;

public interface RepairPartsAllocationService {
    RepairDTO searchRepairDetails(String repairId);
    List<String> getRepairId();
    SparePartsDTO searchPartsDetails(String partId);
    List<String> getSparePartId();

}
