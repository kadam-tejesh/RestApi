package com.example.rest;
import org.hibernate.*;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {
    private static final SessionFactory sf= buildSessionFactory();

    private static SessionFactory buildSessionFactory(){
        try {
            Configuration con = new Configuration().configure();
            con.addAnnotatedClass(Alien.class);
            ServiceRegistry sr = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
            return con.buildSessionFactory(sr);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }
    public static SessionFactory getSf(){
        return sf;
    }
}
