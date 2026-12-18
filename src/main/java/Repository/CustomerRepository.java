package Repository;

import Util.HibernateUtil;
import dto.CustomerDTO;
import entity.CustomerEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.annotations.processing.HQL;

import java.util.List;


public class CustomerRepository {

    public boolean addCustomer(CustomerDTO customerDTO){
        Session session= HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        CustomerEntity customer=new CustomerEntity();
        customer.setCustomerId(customerDTO.getCustomerId());
        customer.setName(customerDTO.getName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        customer.setAdress(customerDTO.getAdress());

        session.persist(customer);
        transaction.commit();
        return true;
    }

    public  int getLastCustomerNumber(){
        Session session=HibernateUtil.getSessionFactory().openSession();
         String HQL="SELECT CustomerId FROM CustomerEntity";
        List<String> ids=session.createQuery(HQL,String.class).getResultList();

        return ids.stream()
                .filter(id -> id !=null&& id.matches("C\\d+"))
                .mapToInt(id ->Integer.parseInt(id.substring(1)))
                .max()
                .orElse(0);
    }
    public List<CustomerEntity> getCustomerDetails(){
        Session session=HibernateUtil.getSessionFactory().openSession();
        return session.createQuery("FROM CustomerEntity",CustomerEntity.class).getResultList();
    }
}
