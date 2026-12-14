package Repository;

import Util.HibernateUtil;
import entity.RepairEntity;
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
}
