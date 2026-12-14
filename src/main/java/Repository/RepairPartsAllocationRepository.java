package Repository;

import Util.HibernateUtil;
import entity.RepairEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;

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

}
