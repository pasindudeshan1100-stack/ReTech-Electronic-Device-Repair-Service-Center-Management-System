
package Service.Impl;

import Repository.RepairHistoryRepository;
import Service.RepairHistoryService;
import dto.AllocatedPartsDTO;
import dto.RepairHistoryDTO;
import entity.AllocatedPartsEntity;
import entity.PaymentEntity;
import entity.RepairEntity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RepairHistoryServiceImpl implements RepairHistoryService {

    private final RepairHistoryRepository repository =
            new RepairHistoryRepository();

    @Override
    public List<RepairHistoryDTO> searchRecords(
            String search,
            LocalDate fromDate,
            LocalDate toDate,
            String status) {

        List<RepairEntity> entities =
                repository.searchRecords(search, fromDate, toDate, status);

        List<RepairHistoryDTO> list = new ArrayList<>();

        if (entities == null || entities.isEmpty()) {
            return list;
        }

        for (RepairEntity entity : entities) {

            RepairHistoryDTO dto = new RepairHistoryDTO();
            dto.setRepairId(entity.getRepairId());

            StringBuilder device = new StringBuilder();

            if (entity.getDeviceType() != null) {
                device.append(entity.getDeviceType());
            }

            if (entity.getBrand() != null) {
                if (!device.isEmpty()) {
                    device.append(" ");
                }
                device.append(entity.getBrand());
            }

            if (entity.getModel() != null) {
                if (!device.isEmpty()) {
                    device.append(" ");
                }
                device.append(entity.getModel());
            }

            dto.setDevice(device.toString());

            dto.setCustomer(entity.getCustomerName());

            dto.setReceivedDate(entity.getReceivedDate());
            dto.setCompletedDate(entity.getCompletedDate());

            dto.setFinalStatus(entity.getStatus());

            dto.setTechnician(entity.getTechnician());
            dto.setReportedFault(entity.getReportedFault());
            dto.setDiagnosis(entity.getDiagnosis());

            Double total = repository.getInvoiceTotal(
                    entity.getRepairId()
            );

            dto.setInvoiceTotal(total == null ? 0.0 : total);

            list.add(dto);
        }

        return list;
    }

    @Override
    public PaymentEntity getInvoice(String repairId) {

        if (repairId == null || repairId.isBlank()) {
            return null;
        }

        return repository.getInvoice(repairId);
    }

    @Override
    public List<AllocatedPartsDTO> getAllocatedParts(String repairId) {

        List<AllocatedPartsDTO> list = new ArrayList<>();

        if (repairId == null || repairId.isBlank()) {
            return list;
        }

        List<AllocatedPartsEntity> entities =
                repository.getAllocatedParts(repairId);

        if (entities == null || entities.isEmpty()) {
            return list;
        }

        for (AllocatedPartsEntity entity : entities) {

            AllocatedPartsDTO dto = new AllocatedPartsDTO();

            dto.setPartId(entity.getPartId());
            dto.setPartName(entity.getPartName());
            dto.setQuantity(entity.getQuantity());
            dto.setUnitPrice(entity.getUnitPrice());
            dto.setTotal(entity.getTotal());

            list.add(dto);
        }

        return list;
    }
}
