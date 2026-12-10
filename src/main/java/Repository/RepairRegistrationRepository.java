package Repository;

import Util.HibernateUtil;
import org.hibernate.Session;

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
}
