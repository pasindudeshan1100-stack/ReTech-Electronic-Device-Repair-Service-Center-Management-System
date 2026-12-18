package Repository;

import Util.HibernateUtil;
import dto.PaymentDTO;
import entity.AllocatedPartsEntity;
import entity.PaymentEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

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
        String HQL=" SELECT seviceCharge FROM RepairEntity WHERE RepairId= :repairId";
        return session.createQuery(HQL,Double.class)
                .setParameter("repairId",repairId)
                .uniqueResult();
    }
    public boolean saveinvoice(PaymentDTO paymentDTO){
        Session session=HibernateUtil.getSessionFactory().openSession();
        Transaction transaction=session.beginTransaction();
        PaymentEntity paymentEntity=new PaymentEntity();
        paymentEntity.setInvoiceId(paymentDTO.getInvoiceId());
        paymentEntity.setInvoiceDate(paymentDTO.getInvoiceDate());
        paymentEntity.setPaymentMethod(paymentDTO.getPaymentMethod());
        paymentEntity.setFullPayment(paymentDTO.getFullPayment());
        paymentEntity.setChangeAmount(paymentDTO.getChange());
        paymentEntity.setAmountPaid(paymentDTO.getAmountPaid());
        paymentEntity.setRepairId(paymentDTO.getRepairId());
        session.persist(paymentEntity);
        transaction.commit();
        return true;
    }
}
