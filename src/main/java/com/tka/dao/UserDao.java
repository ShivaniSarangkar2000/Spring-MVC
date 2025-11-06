package com.tka.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.User;

@Repository
public class UserDao {

	@Autowired
	SessionFactory factory;

	public boolean registerUser(User user) {
        boolean isRegister = false;
        Session session = null;
        try {
            session = factory.openSession();
            session.beginTransaction();
            session.save(user);
            session.getTransaction().commit();
            isRegister = true;
        } catch (Exception e) {
            if (session != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }
        return isRegister;
    }
	
	public List<User> allusers() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(User.class);
		List<User> list = criteria.list();
		session.close();
		return list;

	}

	public void deleteUser(String username) {
	try {
		Session session = factory.openSession();
		User user = session.get(User.class, username);
		if(user !=null) {
			session.delete(user);
			session.beginTransaction().commit();
			session.close();
		}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	
	}
}
