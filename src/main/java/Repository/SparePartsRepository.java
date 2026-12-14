package Repository;

import Util.HibernateUtil;
import dto.SparePartsDTO;
import entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class SparePartsRepository {

    public boolean addSparePart(SparePartsDTO sparePartsDTO){
        Session session= HibernateUtil.getSessionFactory().openSession();
        Transaction transaction=session.beginTransaction();

        SparePartsEntity sparePartsEntity=new SparePartsEntity();
        sparePartsEntity.setPartId(sparePartsDTO.getPartId());
        sparePartsEntity.setPartName(sparePartsDTO.getPartName());
        sparePartsEntity.setCategory(sparePartsDTO.getCategory());
        sparePartsEntity.setCompatibleDevice(sparePartsDTO.getCompatibleDevice());
        sparePartsEntity.setStockQuantity(Integer.valueOf(String.valueOf(sparePartsDTO.getStockQuantity())));
        sparePartsEntity.setMinimumStockLevel(Integer.valueOf(String.valueOf(sparePartsDTO.getMinimumStockLevel())));
        sparePartsEntity.setUnitPrice(Double.valueOf(String.valueOf(sparePartsDTO.getUnitPrice())));
        session.persist(sparePartsEntity);
        transaction.commit();
        return true;
    }

    public int getLastNumber() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            String HQL = "SELECT partId FROM SparePartsEntity";

            List<String> ids = session.createQuery(HQL, String.class).getResultList();

            return ids.stream()
                    .filter(id -> id != null && id.matches("SP\\d+"))
                    .mapToInt(id -> Integer.parseInt(id.substring(2)))
                    .max()
                    .orElse(0);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> getAllCategory(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        String HQL="SELECT category FROM SparePartsEntity";

        return session.createQuery(HQL,String.class).getResultList();
    }
    public List<SparePartsEntity> getAllSpareDetails(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        return session.createQuery("FROM SparePartsEntity", SparePartsEntity.class).getResultList();
    }
}
