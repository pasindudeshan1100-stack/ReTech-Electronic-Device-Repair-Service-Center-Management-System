package Repository;

import Util.HibernateUtil;
import entity.PaymentEntity;
import entity.RepairEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReportsRepository {
    public Long getCompletedRepairCount(
            LocalDate fromDate, LocalDate toDate) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT COUNT(r) FROM RepairEntity r " +
                                    "WHERE r.Status = :status " +
                                    "AND r.completedDate >= :fromDate " +
                                    "AND r.completedDate <= :toDate",
                            Long.class
                    )
                    .setParameter("status", "Collected")
                    .setParameter("fromDate", fromDate)
                    .setParameter("toDate", toDate)
                    .getSingleResult();
        }
    }

    public Double getTotalRevenue(
            LocalDate fromDate, LocalDate toDate) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            Double total = session.createQuery(
                            "SELECT SUM(p.fullPayment) FROM PaymentEntity p " +
                                    "WHERE p.invoiceDate >= :fromDate " +
                                    "AND p.invoiceDate <= :toDate",
                            Double.class
                    )
                    .setParameter("fromDate", fromDate)
                    .setParameter("toDate", toDate)
                    .getSingleResult();

            return total == null ? 0.0 : total;
        }
    }

    public Map<String, Long> getRepairStatusCounts(
            LocalDate fromDate, LocalDate toDate) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            List<Object[]> results = session.createQuery(
                            "SELECT r.Status, COUNT(r) " +
                                    "FROM RepairEntity r " +
                                    "WHERE r.receivedDate >= :fromDate " +
                                    "AND r.receivedDate <= :toDate " +
                                    "GROUP BY r.Status",
                            Object[].class
                    )
                    .setParameter("fromDate", fromDate)
                    .setParameter("toDate", toDate)
                    .getResultList();

            Map<String, Long> statusMap = new LinkedHashMap<>();

            statusMap.put("Received", 0L);
            statusMap.put("Diagnosing", 0L);
            statusMap.put("In Progress", 0L);
            statusMap.put("Ready for Collection", 0L);
            statusMap.put("Collected", 0L);
            statusMap.put("Cancelled", 0L);

            for (Object[] row : results) {
                String status = (String) row[0];
                Long count = (Long) row[1];

                if (status != null && statusMap.containsKey(status)) {
                    statusMap.put(status, count);
                }
            }

            return statusMap;
        }
    }

    public List<PaymentEntity> getPaymentsBetween(
            LocalDate fromDate, LocalDate toDate) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "FROM PaymentEntity p " +
                                    "WHERE p.invoiceDate >= :fromDate " +
                                    "AND p.invoiceDate <= :toDate " +
                                    "ORDER BY p.invoiceDate",
                            PaymentEntity.class
                    )
                    .setParameter("fromDate", fromDate)
                    .setParameter("toDate", toDate)
                    .getResultList();
        }
    }

    public List<SparePartsEntity> getLowStockParts() {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM SparePartsEntity s " +
                            "WHERE s.stockQuantity <= s.minimumStockLevel " +
                            "ORDER BY s.stockQuantity ASC",
                    SparePartsEntity.class
            ).getResultList();
        }
    }
}
