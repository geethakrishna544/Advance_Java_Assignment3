package com.assign3.dao;

import com.assign3.model.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProductDAO {

    public void saveOrUpdate(Product p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.saveOrUpdate(p);
        tx.commit();
        s.close();
    }

    public Product find(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Product p = s.get(Product.class, id);
        s.close();
        return p;
    }

    public void delete(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Product p = s.get(Product.class, id);
        if (p != null) s.delete(p);
        tx.commit();
        s.close();
    }

    public List<Product> listAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery("from Product", Product.class).list();
        s.close();
        return list;
    }

    public long totalImageBytes() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Long total = s.createQuery("select coalesce(sum(p.imageSize),0) from Product p", Long.class).uniqueResult();
        s.close();
        return total==null?0:total;
    }
}
