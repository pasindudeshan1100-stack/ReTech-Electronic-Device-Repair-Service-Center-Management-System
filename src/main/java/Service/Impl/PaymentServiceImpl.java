package Service.Impl;

import Repository.PaymentRepository;
import Service.PaymentService;
import dto.AllocatedPartsDTO;
import entity.AllocatedPartsEntity;

import java.util.ArrayList;
import java.util.List;

public class PaymentServiceImpl implements PaymentService {

    PaymentRepository repository=new PaymentRepository();
    @Override
    public List<AllocatedPartsDTO> getAllocatedPartsDetails(String repairId) {
        List<AllocatedPartsEntity> allocatedPartsEntities=repository.getAllocatedPartsDetails(repairId);
        ArrayList<AllocatedPartsDTO> allocatedPartsList=new ArrayList<>();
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
    public Double getServiceCharge(String repairId) {
        return repository.getServiceCharge(repairId);
    }
}
