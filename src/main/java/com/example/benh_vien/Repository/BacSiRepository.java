package com.example.benh_vien.Repository;

import com.example.benh_vien.Model.BacSi;
import com.example.benh_vien.Utility.HibernateConfig;
import org.hibernate.Hibernate;
import org.hibernate.Session;

import java.util.List;

public class BacSiRepository {
    private Session session = null;

    public BacSiRepository(){
        session = HibernateConfig.getFACTORY().openSession();
    }

    public List<BacSi> getAll(){
        return session.createQuery("SELECT bs FROM BacSi bs").list();
    }

    public BacSi getByID(Integer id){
        return session.find(BacSi.class, id);
    }

    public void them(BacSi bacSi){
        try{
            session.getTransaction().begin();
            session.save(bacSi);
            session.getTransaction().commit();
        }catch(Exception e){
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    public void sua(BacSi bacSi){
        try{
            session.getTransaction().begin();
            session.merge(bacSi);
            session.getTransaction().commit();
        }catch(Exception e){
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    public void xoa(Integer id){
        try{
            session.getTransaction().begin();
            session.remove(this.getByID(id));
            session.getTransaction().commit();
        }catch(Exception e){
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
}
