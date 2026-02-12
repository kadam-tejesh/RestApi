package com.example.rest;
import java.util.*;
import org.hibernate.*;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.service.ServiceRegistry;


public class AlienRepo {

    public List<Alien> getAliens(){
        try{

            Session session=HibernateUtil.getSf().openSession();
            Transaction tr= session.beginTransaction();;
            Query q=session.createQuery("from StudentDetails");
            List<Alien> aliens=(List<Alien>) q.list();
            tr.commit();
            return aliens;

        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return new ArrayList<>();
    }
    public Alien getAlien(int marks){
        Alien x=new Alien();
        try {

            Session session = HibernateUtil.getSf().openSession();
            Transaction tr = session.beginTransaction();
            Query q = session.createQuery("select name,marks from StudentDetails where marks= :marks");
            q.setParameter("marks",marks);
            Object[] result=(Object[])q.uniqueResult();

            if(result!=null) {

                x.setName((String) result[0]);
                x.setMarks((Integer) result[1]);
                tr.commit();
                return x;
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }
    public void create(Alien a){
        try {

            Session session = HibernateUtil.getSf().openSession();
            Transaction tr = session.beginTransaction();
            session.persist(a);
            tr.commit();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void update(Alien a){
        try{
             int marks=a.getMarks();
            String name=a.getName();
            Session session=HibernateUtil.getSf().openSession();
            Transaction tr=session.beginTransaction();

            Query q=session.createQuery("update StudentDetails set name= :name where marks= :marks");
            q.setParameter("name",name);
            q.setParameter("marks",marks);
            int rows= q.executeUpdate();
            tr.commit();
            System.out.println(rows+"rows effected");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void delete(Alien a){
        try{
            int marks=a.getMarks();
            String name=a.getName();
            Session session=HibernateUtil.getSf().openSession();
            Transaction tr=session.beginTransaction();
            Query q=session.createQuery("delete from StudentDetails where marks= :marks");
            q.setParameter("marks",marks);
            int rows=q.executeUpdate();
            tr.commit();
            System.out.println(rows+"rows effected");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

}
