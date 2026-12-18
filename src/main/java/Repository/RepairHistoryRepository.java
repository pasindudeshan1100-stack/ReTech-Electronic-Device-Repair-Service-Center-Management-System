
package Repository;

import Util.HibernateUtil;
import entity.AllocatedPartsEntity;
import entity.PaymentEntity;
import entity.RepairEntity;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepairHistoryRepository {

    public List<RepairEntity> searchRecords(
            String search,
            LocalDate fromDate,
            LocalDate toDate,
            String status) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            StringBuilder hql =
                    new StringBuilder("FROM RepairEntity r WHERE 1=1");

            Map<String, Object> parameters = new HashMap<>();

            if (search != null && !search.isBlank()) {

                hql.append(" AND (")
                        .append("LOWER(r.RepairId) LIKE :search ")
                        .append("OR LOWER(r.customerName) LIKE :search ")
                        .append("OR LOWER(r.deviceType) LIKE :search ")
                        .append("OR LOWER(r.brand) LIKE :search ")
                        .append("OR LOWER(r.model) LIKE :search")
                        .append(")");

                parameters.put(
                        "search",
                        "%" + search.trim().toLowerCase() + "%"
                );
            }

            if (fromDate != null) {
                hql.append(" AND r.receivedDate >= :fromDate");
                parameters.put("fromDate", fromDate);
            }

            if (toDate != null) {
                hql.append(" AND r.receivedDate <= :toDate");
                parameters.put("toDate", toDate);
            }

            if (status != null
                    && !status.isBlank()
                    && !status.equals("All Statuses")) {

                hql.append(" AND r.Status = :status");
                parameters.put("status", status);
            }

            hql.append(" ORDER BY r.receivedDate DESC");

            var query = session.createQuery(
                    hql.toString(),
                    RepairEntity.class
            );

            parameters.forEach(query::setParameter);

            return query.getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(
                    "Error while searching repair history records.", e
            );
        }
    }

    public Double getInvoiceTotal(String repairId) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            List<Double> results = session.createQuery(
                            "SELECT p.fullPayment FROM PaymentEntity p " +
                                    "WHERE p.repairId = :repairId " +
                                    "ORDER BY p.invoiceDate DESC",
                            Double.class
                    )
                    .setParameter("repairId", repairId)
                    .setMaxResults(1)
                    .getResultList();

            return results.isEmpty() ? 0.0 : results.get(0);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(
                    "Error while loading invoice total.", e
            );
        }
    }

    public PaymentEntity getInvoice(String repairId) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            List<PaymentEntity> results = session.createQuery(
                            "FROM PaymentEntity p " +
                                    "WHERE p.repairId = :repairId " +
                                    "ORDER BY p.invoiceDate DESC",
                            PaymentEntity.class
                    )
                    .setParameter("repairId", repairId)
                    .setMaxResults(1)
                    .getResultList();

            return results.isEmpty() ? null : results.get(0);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(
                    "Error while loading saved invoice.", e
            );
        }
    }

    public List<AllocatedPartsEntity> getAllocatedParts(String repairId) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "FROM AllocatedPartsEntity a " +
                                    "WHERE a.repairId = :repairId",
                            AllocatedPartsEntity.class
                    )
                    .setParameter("repairId", repairId)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(
                    "Error while loading allocated parts.", e
            );
        }
    }
}
