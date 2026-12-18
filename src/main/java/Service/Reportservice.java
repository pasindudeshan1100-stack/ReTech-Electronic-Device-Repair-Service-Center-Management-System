package Service;

import entity.PaymentEntity;
import entity.SparePartsEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface Reportservice {

    Long getCompletedRepairCount(
            LocalDate fromDate, LocalDate toDate);

    Double getTotalRevenue(
            LocalDate fromDate, LocalDate toDate);

    Map<String, Long> getRepairStatusCounts(
            LocalDate fromDate, LocalDate toDate);

    List<PaymentEntity> getPaymentsBetween(
            LocalDate fromDate, LocalDate toDate);

    List<SparePartsEntity> getLowStockParts();
}
