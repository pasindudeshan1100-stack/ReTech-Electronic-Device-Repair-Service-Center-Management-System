package Service.Impl;

import Repository.RepairRegistrationRepository;
import Service.RepairRegistrationService;

import java.util.List;

public class RepairRegistrationServiceImpl implements RepairRegistrationService {

    RepairRegistrationRepository repository=new RepairRegistrationRepository();
    @Override
    public String generateRepairId() {
      int lastNumber= repository.getLastNumber();
      return String.format("R%03d",lastNumber+1);
    }

    @Override
    public List<String> getAllDeviceTypes() {
        return repository.getAllDeviceTypes();
    }

    @Override
    public List<String> getAllCustomers() {
        return repository.getCustomerNames();
    }
}
