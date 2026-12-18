package Util;

import entity.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private HibernateUtil(){
    }
    private static final SessionFactory sessionFactory=new Configuration().configure("Hibernate.cfg.xml")
            .addAnnotatedClass(LoginEntity.class)
            .addAnnotatedClass(CustomerEntity.class)
            .addAnnotatedClass(RepairEntity.class)
            .addAnnotatedClass(SparePartsEntity.class)
            .addAnnotatedClass(AllocatedPartsEntity.class)
            .addAnnotatedClass(repairAllocationEntity.class)
            .addAnnotatedClass(PaymentEntity.class)
            .buildSessionFactory();
    public static  SessionFactory getSessionFactory(){
        return sessionFactory;
    }




}
