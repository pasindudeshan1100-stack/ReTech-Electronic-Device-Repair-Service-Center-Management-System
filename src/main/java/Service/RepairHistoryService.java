package Service;

import dto.AllocatedPartsDTO;
import dto.RepairHistoryDTO;
import entity.PaymentEntity;

import java.time.LocalDate;
import java.util.List;

public interface RepairHistoryService {
    List<RepairHistoryDTO> searchRecords(
            String search,
            LocalDate fromDate,
            LocalDate toDate,
            String status);

    PaymentEntity getInvoice(String repairId);

    List<AllocatedPartsDTO> getAllocatedParts(String repairId);
}
