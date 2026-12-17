package Service;

import dto.AllocatedPartsDTO;
import dto.PaymentDTO;

import java.util.List;

public interface PaymentService {
    List<AllocatedPartsDTO> getAllocatedPartsDetails(String repairId);
    Double getServiceCharge(String repairId);
    boolean saveInvoice(PaymentDTO paymentDTO);
}
