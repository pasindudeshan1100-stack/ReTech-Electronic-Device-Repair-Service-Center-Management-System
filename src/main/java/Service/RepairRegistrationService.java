package Service;

import dto.RepairDTO;

import java.util.List;

public interface RepairRegistrationService {

    String generateRepairId();
    List<String> getAllDeviceTypes();
    List<String> getAllCustomers();
    List<String> getTechnicianNames();
    boolean addRepair(RepairDTO repairDTO);
    List<RepairDTO> getAllRepairDetails();
    boolean updateRepair(RepairDTO repairDTO);
    boolean deleteRepair(String repairId);
}
