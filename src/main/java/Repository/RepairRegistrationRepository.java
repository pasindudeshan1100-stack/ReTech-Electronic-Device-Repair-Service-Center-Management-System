package Repository;

import Util.HibernateUtil;
import dto.RepairDTO;
import entity.CustomerEntity;
import entity.RepairEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.List;

public class RepairRegistrationRepository {

    public int getLastNumber(){
        Session session= HibernateUtil.getSessionFactory().openSession();
        String HQL="SELECT RepairId FROM RepairEntity";
        List<String>ids=session.createQuery(HQL,String.class).getResultList();

        return ids.stream()
                .filter(id ->id !=null && id.matches("R\\d+"))
                .mapToInt(id -> Integer.parseInt(id.substring(1)))
                .max()
                .orElse(0);
    }
    public List<String> getAllDeviceTypes(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        String HQL="SELECT deviceType FROM RepairEntity";

        return session.createQuery(HQL,String.class).getResultList();
    }
    public List<String> getCustomerNames(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        String HQL="SELECT name FROM CustomerEntity";
        return session.createQuery(HQL,String.class).getResultList();
    }
    public List<String> getTechnicianNames(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        String HQL="SELECT technician FROM RepairEntity";
        return session.createQuery(HQL,String.class).getResultList();
    }
    public boolean addRepair(RepairDTO repairDTO){
        Session session=HibernateUtil.getSessionFactory().openSession();
        Transaction transaction=session.beginTransaction();
        RepairEntity repairEntity=new RepairEntity();
        repairEntity.setRepairId(repairDTO.getRepairId());
        repairEntity.setCustomerName(repairDTO.getCustomerName());
        repairEntity.setDeviceType(repairDTO.getDeviceType());
        repairEntity.setBrand(repairDTO.getBrand());
        repairEntity.setModel(repairDTO.getModel());
        repairEntity.setSerialNumber(repairDTO.getSerialNumber());
        repairEntity.setTechnician(repairDTO.getTechnician());
        repairEntity.setReceivedDate(repairDTO.getReceivedDate());
        repairEntity.setEstimatedCompletionDate(repairDTO.getEstimatedCompletionDate());
        repairEntity.setStatus(repairDTO.getStatus());
        repairEntity.setReportedFault(repairDTO.getReportedFault());
        repairEntity.setSeviceCharge(repairDTO.getSeviceCharge());
        repairEntity.setCompletedDate(LocalDate.now());
        session.persist(repairEntity);
        transaction.commit();
        return  true;
    }
    public List<RepairEntity> getRepairDetails(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        return session.createQuery("FROM RepairEntity", RepairEntity.class).getResultList();
    }
    public boolean updateRepair(RepairDTO repairDTO) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            RepairEntity repairEntity = session.find(
                    RepairEntity.class,
                    repairDTO.getRepairId()
            );

            if (repairEntity == null) {
                transaction.rollback();
                return false;
            }

            repairEntity.setStatus(repairDTO.getStatus());

            session.merge(repairEntity);

            transaction.commit();

            return true;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;
        }
    }
    public boolean deleteRepair(String repairId) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            RepairEntity repairEntity = session.find(
                    RepairEntity.class,
                    repairId
            );

            if (repairEntity == null) {
                return false;
            }

            session.remove(repairEntity);

            transaction.commit();

            return true;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;
        }
    }
}
