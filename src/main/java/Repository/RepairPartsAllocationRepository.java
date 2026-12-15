package Repository;

import Util.HibernateUtil;
import dto.AllocatedPartsDTO;
import entity.AllocatedPartsEntity;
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
}
