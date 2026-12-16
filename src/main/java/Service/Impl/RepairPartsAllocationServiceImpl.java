package Service.Impl;

import Repository.RepairPartsAllocationRepository;
import Service.RepairPartsAllocationService;
import dto.AllocatedPartsDTO;
import dto.RepairAllocationDTO;
import dto.RepairDTO;
import dto.SparePartsDTO;
import entity.AllocatedPartsEntity;
import entity.RepairEntity;
import entity.SparePartsEntity;

import java.util.ArrayList;
import java.util.List;

public class RepairPartsAllocationServiceImpl implements RepairPartsAllocationService {

    RepairPartsAllocationRepository repository = new RepairPartsAllocationRepository();

    @Override
    public RepairDTO searchRepairDetails(String repairId) {
        RepairEntity entity = repository.searchRepair(repairId);
        if (entity == null) {
            return null;
        }
        RepairDTO dto = new RepairDTO();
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
        SparePartsEntity entity = repository.searchSpareParts(partId);
        if (entity == null) {
            return null;
        }
        SparePartsDTO partsDTO = new SparePartsDTO();
        partsDTO.setPartName(entity.getPartName());
        partsDTO.setUnitPrice(entity.getUnitPrice());
        partsDTO.setStockQuantity(entity.getStockQuantity());
        return partsDTO;
    }

    @Override
    public List<String> getSparePartId() {
        return repository.getPartId();
    }

    @Override
    public boolean reducestock(String partId, int usedQuantity) {
        SparePartsEntity sparePartsEntity = repository.searchSpareParts(partId);
        if (sparePartsEntity == null) {
            return false;
        }
        int currentStock = sparePartsEntity.getStockQuantity();
        if (usedQuantity <= 0 || usedQuantity > currentStock) {
            return false;
        }
        sparePartsEntity.setStockQuantity(currentStock-usedQuantity);
        return repository.reduceStock(sparePartsEntity);
    }

    @Override
    public boolean addAllocatedParts(AllocatedPartsDTO allocatedPartsDTO) {
        return repository.addParts(allocatedPartsDTO);
    }

    @Override
    public List<AllocatedPartsDTO> getAllocatedPartsDetails() {
        List<AllocatedPartsEntity> allocatedPartsEntities=repository.getAllocatedPartsDetails();
        ArrayList<AllocatedPartsDTO>allocatedPartsList=new ArrayList<>();
        allocatedPartsEntities.forEach(allocatedPartsEntity->{
            AllocatedPartsDTO allocatedPartsDTO=new AllocatedPartsDTO();
            allocatedPartsDTO.setPartId(allocatedPartsEntity.getPartId());
            allocatedPartsDTO.setPartName(allocatedPartsEntity.getPartName());
            allocatedPartsDTO.setQuantity(allocatedPartsEntity.getQuantity());
            allocatedPartsDTO.setUnitPrice(allocatedPartsEntity.getUnitPrice());
            allocatedPartsDTO.setTotal(allocatedPartsEntity.getTotal());
            allocatedPartsList.add(allocatedPartsDTO);

                }

                );
        return allocatedPartsList;
    }

    @Override
    public Double getGrandTotal(String repairId) {
        return repository.getGrandTotal(repairId);
    }

    @Override
    public boolean saveAllocation(RepairAllocationDTO repairAllocationDTO) {
        return repository.saveAllocation(repairAllocationDTO);
    }


}
