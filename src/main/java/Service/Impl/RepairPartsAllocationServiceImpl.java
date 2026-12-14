package Service.Impl;

import Repository.RepairPartsAllocationRepository;
import Service.RepairPartsAllocationService;
import dto.RepairDTO;
import entity.RepairEntity;

import java.util.List;

public class RepairPartsAllocationServiceImpl implements RepairPartsAllocationService {

  RepairPartsAllocationRepository repository=new RepairPartsAllocationRepository();
    @Override
    public RepairDTO searchRepairDetails(String repairId) {
        RepairEntity entity= repository.searchRepair(repairId);
        if (entity==null){
            return null;
        }
        RepairDTO dto=new RepairDTO();
        dto.setCustomerName(entity.getCustomerName());
        dto.setDeviceType(entity.getDeviceType());
        dto.setStatus(entity.getStatus());

        return dto;
    }

    @Override
    public List<String> getRepairId() {
        return repository.getRepairId();
    }


}
