package Service.Impl;

import Repository.RepairRegistrationRepository;
import Service.RepairRegistrationService;
import dto.RepairDTO;
import entity.RepairEntity;

import java.util.ArrayList;
import java.util.List;

public class RepairRegistrationServiceImpl implements RepairRegistrationService {

    RepairRegistrationRepository repository=new RepairRegistrationRepository();
    @Override
    public String generateRepairId() {
      int lastNumber= repository.getLastNumber();
      return String.format("R%03d",lastNumber+1);
    }
    @Override
    public boolean updateRepair(RepairDTO repairDTO) {
        return repository.updateRepair(repairDTO);
    }

    @Override
    public List<String> getAllDeviceTypes() {
        return repository.getAllDeviceTypes();
    }

    @Override
    public List<String> getAllCustomers() {
        return repository.getCustomerNames();
    }

    @Override
    public List<String> getTechnicianNames() {
        return repository.getTechnicianNames();
    }

    @Override
    public boolean addRepair(RepairDTO repairDTO) {
        return repository.addRepair(repairDTO);
    }

    @Override
    public List<RepairDTO> getAllRepairDetails() {
        List<RepairEntity> repairEntityList=repository.getRepairDetails();
        ArrayList<RepairDTO>repairList=new ArrayList<>();
        repairEntityList.forEach(repairEntity -> {

            RepairDTO repairDTO=new RepairDTO();
            repairDTO.setRepairId(repairEntity.getRepairId());
            repairDTO.setDeviceType(repairEntity.getDeviceType());
            repairDTO.setModel(repairEntity.getModel());
            repairDTO.setBrand(repairEntity.getBrand() );
            repairDTO.setSerialNumber(repairEntity.getSerialNumber());
            repairDTO.setReportedFault(repairEntity.getReportedFault());
            repairDTO.setTechnician(repairEntity.getTechnician());
            repairDTO.setStatus(repairEntity.getStatus());
            repairDTO.setEstimatedCompletionDate(repairEntity.getEstimatedCompletionDate());
            repairDTO.setReceivedDate(repairEntity.getReceivedDate());
            repairDTO.setSeviceCharge(repairEntity.getSeviceCharge());
            repairDTO.setCustomerName(repairEntity.getCustomerName());
            repairList.add(repairDTO);
        });
        return repairList;
    }
    @Override
    public boolean deleteRepair(String repairId) {
        return repository.deleteRepair(repairId);
    }
}
