package Util;

import entity.LoginEntity;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private HibernateUtil(){
    }
    private static final SessionFactory sessionFactory=new Configuration().configure("Hibernate.cfg.xml")
            .addAnnotatedClass(LoginEntity.class)
            .buildSessionFactory();
    public static  SessionFactory getSessionFactory(){
        return sessionFactory;
    }




}
