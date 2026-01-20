package com.example.benh_vien.Repository;

import com.example.benh_vien.Model.BacSi;
import com.example.benh_vien.Model.BenhVien;
import com.example.benh_vien.Utility.HibernateConfig;
import org.hibernate.Session;

import java.util.List;

public class BenhVienRepository {
    private Session session = null;

    public BenhVienRepository(){
        session = HibernateConfig.getFACTORY().openSession();
    }

    public List<BenhVien> getAll(){
        return session.createQuery("SELECT bv FROM BenhVien bv").list();
    }

    public BenhVien getByID(Integer id){
        return session.find(BenhVien.class, id);
    }
}
