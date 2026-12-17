package Service;

import dto.AllocatedPartsDTO;

import java.util.List;

public interface PaymentService {
    List<AllocatedPartsDTO> getAllocatedPartsDetails(String repairId);
    Double getServiceCharge(String repairId);

}
