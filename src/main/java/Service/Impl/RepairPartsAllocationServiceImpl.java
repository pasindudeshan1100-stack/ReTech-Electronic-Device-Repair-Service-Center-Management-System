package Service.Impl;

import Repository.RepairPartsAllocationRepository;
import Service.RepairPartsAllocationService;
import dto.RepairDTO;
import dto.SparePartsDTO;
import entity.RepairEntity;
import entity.SparePartsEntity;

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

    @Override
    public SparePartsDTO searchPartsDetails(String partId) {
        SparePartsEntity entity=repository.searchSpareParts(partId);
        if (entity == null){
            return null;
        }
        SparePartsDTO partsDTO=new SparePartsDTO();
        partsDTO.setPartName(entity.getPartName());
        partsDTO.setUnitPrice(entity.getUnitPrice());
        partsDTO.setStockQuantity(entity.getStockQuantity());
        return partsDTO;
    }

    @Override
    public List<String> getSparePartId() {
        return repository.getPartId();
    }


}
