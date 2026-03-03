package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

    public void insertProduct(Product p){
        Session s=HibernateUtil.getFactory().openSession();
        Transaction t=s.beginTransaction();
        s.save(p);
        t.commit();
        s.close();
        System.out.println("Inserted");
    }

    public Product getProduct(int id){
        Session s=HibernateUtil.getFactory().openSession();
        Product p=s.get(Product.class,id);
        s.close();
        return p;
    }

    public void updateProduct(int id,double price,int qty){
        Session s=HibernateUtil.getFactory().openSession();
        Transaction t=s.beginTransaction();

        Product p=s.get(Product.class,id);
        if(p!=null){
            p.setPrice(price);
            p.setQuantity(qty);
            s.update(p);
            System.out.println("Updated");
        }

        t.commit();
        s.close();
    }

    public void deleteProduct(int id){
        Session s=HibernateUtil.getFactory().openSession();
        Transaction t=s.beginTransaction();

        Product p=s.get(Product.class,id);
        if(p!=null){
            s.delete(p);
            System.out.println("Deleted");
        }

        t.commit();
        s.close();
    }
}
