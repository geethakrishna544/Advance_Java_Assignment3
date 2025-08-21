package com.assign3.dao;

import com.assign3.model.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class UserDAO {

    public User findByUsername(String username) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Query<User> q = s.createQuery("from User where username=:u", User.class);
        q.setParameter("u", username);
        User u = q.uniqueResult();
        s.close();
        return u;
    }

    public void save(User u) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(u);
        tx.commit();
        s.close();
    }
}
