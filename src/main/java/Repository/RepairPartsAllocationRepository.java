package Repository;

import Util.HibernateUtil;
import dto.AllocatedPartsDTO;
import dto.RepairAllocationDTO;
import entity.AllocatedPartsEntity;
import entity.repairAllocationEntity;
import entity.RepairEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class RepairPartsAllocationRepository {

    public RepairEntity searchRepair(String RepairId){
        Session session= HibernateUtil.getSessionFactory().openSession();
        return session.find(RepairEntity.class,RepairId);
    }
    public List<String> getRepairId(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        String HQL="SELECT RepairId FROM RepairEntity";
        return session.createQuery(HQL,String.class).getResultList();
    }
    public SparePartsEntity searchSpareParts(String id){
        Session session=HibernateUtil.getSessionFactory().openSession();
        return session.find(SparePartsEntity.class,id);

    }
    public List<String>  getPartId() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        String HQL = "SELECT partId FROM SparePartsEntity";
        return session.createQuery(HQL, String.class).getResultList();
    }
     public boolean reduceStock(SparePartsEntity sparePartsEntity){
       try {
           Session session = HibernateUtil.getSessionFactory().openSession();
           Transaction transaction = session.beginTransaction();
           session.merge(sparePartsEntity);
           transaction.commit();
           return true;
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
     }
     public boolean addParts(AllocatedPartsDTO allocatedPartsDTO){

        Session session=HibernateUtil.getSessionFactory().openSession();
        Transaction transaction=session.beginTransaction();
         AllocatedPartsEntity allocatedPartsEntity=new AllocatedPartsEntity();
         allocatedPartsEntity.setRepairId(allocatedPartsDTO.getRepairId());
         allocatedPartsEntity.setPartId(allocatedPartsDTO.getPartId());
         allocatedPartsEntity.setPartName(allocatedPartsDTO.getPartName());
         allocatedPartsEntity.setQuantity(allocatedPartsDTO.getQuantity());
         allocatedPartsEntity.setUnitPrice(allocatedPartsDTO.getUnitPrice());
         allocatedPartsEntity.setTotal(allocatedPartsDTO.getTotal());
         session.persist(allocatedPartsEntity);
         transaction.commit();
         return true;

     }
     public List<AllocatedPartsEntity> getAllocatedPartsDetails(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        return session.createQuery("FROM AllocatedPartsEntity", AllocatedPartsEntity.class).getResultList();

     }

     public boolean saveAllocation(RepairAllocationDTO repairAllocationDTO){
       try {
           Session session = HibernateUtil.getSessionFactory().openSession();
           Transaction transaction = session.beginTransaction();
           repairAllocationEntity repairAllocationEntity = new repairAllocationEntity();
           repairAllocationEntity.setRepairId(repairAllocationDTO.getRepairId());
           repairAllocationEntity.setGrandTotal(repairAllocationDTO.getGrandTotal());
           repairAllocationEntity.setAllocatedDate(repairAllocationDTO.getAllocatedDate());
           session.persist(repairAllocationEntity);
           transaction.commit();
           return true;
       } catch (Exception e) {
           throw new RuntimeException(e);
       }

     }

     public Double getGrandTotal(String repairId){
        Session session=HibernateUtil.getSessionFactory().openSession();
        String HQL="SELECT grandTotal FROM repairAllocationEntity WHERE repairId = :repairId";
        return session.createQuery(HQL,Double.class)
                .setParameter("repairId",repairId)
                .setMaxResults(1)
                .uniqueResult();

    }
}
