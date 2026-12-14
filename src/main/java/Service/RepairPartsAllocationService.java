package Service;

import dto.RepairDTO;

import java.util.List;

public interface RepairPartsAllocationService {
    RepairDTO searchRepairDetails(String repairId);
    List<String> getRepairId();
}
