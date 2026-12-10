package Service;

import java.util.List;

public interface RepairRegistrationService {

    String generateRepairId();
    List<String> getAllDeviceTypes();
    List<String> getAllCustomers();
}
