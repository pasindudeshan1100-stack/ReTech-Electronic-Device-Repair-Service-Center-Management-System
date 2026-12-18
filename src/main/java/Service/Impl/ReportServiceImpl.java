package Service.Impl;

import Repository.ReportsRepository;
import Service.Reportservice;
import entity.PaymentEntity;
import entity.SparePartsEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class ReportServiceImpl implements Reportservice {


    private final ReportsRepository repository =
            new ReportsRepository();

    @Override
    public Long getCompletedRepairCount(
            LocalDate fromDate, LocalDate toDate) {

        return repository.getCompletedRepairCount(fromDate, toDate);
    }

    @Override
    public Double getTotalRevenue(
            LocalDate fromDate, LocalDate toDate) {

        return repository.getTotalRevenue(fromDate, toDate);
    }

    @Override
    public Map<String, Long> getRepairStatusCounts(
            LocalDate fromDate, LocalDate toDate) {

        return repository.getRepairStatusCounts(fromDate, toDate);
    }

    @Override
    public List<PaymentEntity> getPaymentsBetween(
            LocalDate fromDate, LocalDate toDate) {

        return repository.getPaymentsBetween(fromDate, toDate);
    }

    @Override
    public List<SparePartsEntity> getLowStockParts() {

        return repository.getLowStockParts();
    }

}
