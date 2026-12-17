package Repository;

import Util.HibernateUtil;
import entity.AllocatedPartsEntity;
import org.hibernate.Session;

import java.util.List;

public class PaymentRepository {

    public List<AllocatedPartsEntity> getAllocatedPartsDetails(String repairId) {

        Session session =HibernateUtil.getSessionFactory().openSession();
        try {

            String hql = "FROM AllocatedPartsEntity WHERE repairId = :repairId";

            return session.createQuery(
                    hql,
                    AllocatedPartsEntity.class
            ).setParameter("repairId",repairId)
                    .getResultList();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public Double getServiceCharge(String repairId){
        Session session=HibernateUtil.getSessionFactory().openSession();
        String HQL=" SELECT seviceCharge from RepairEntity WHERE repairId= :repairId";
        return session.createQuery(HQL,Double.class)
                .setParameter("repairId",repairId)
                .uniqueResult();
    }
}
