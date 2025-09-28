package com.oep.daoimpl;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.oep.dao.UserDao;
import com.oep.pojo.Candidate;
import com.oep.pojo.User;

@Component
public class UserDaoImpl implements UserDao {
	
	@Autowired
	private HibernateTemplate hTemplate;

	@Override
	@Transactional // Needed for Hibernate session management
    public String addUser(User u, String party, String bio) {

        if (Period.between(u.getDob(), LocalDate.now()).getYears() < 18) {
            return null;
        }

        String prefix = u.getRole().toString();
        String suffix = u.getName().charAt(0) + "";
        String userId = prefix + User.getCount() + suffix;
        u.setId(userId);

        try {        	
            if ("CANDIDATE".equals(u.getRole().toString()) && party != null && bio != null) {
            	Candidate c = new Candidate(u.getName(), u.getEmail(), u.getPassword(), u.getRole(), u.getDob(), party, bio);
            	c.setId(userId);
                hTemplate.save(c);
            }
            else {
            	hTemplate.save(u);
            }
            
            return userId;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

	
	@Autowired
	private SessionFactory sessionFactory;  // Hibernate session factory injected by Spring
	@Override
	public User checkUser(String email, String password) {
		
		 // Get current Hibernate session
		Session session = sessionFactory.getCurrentSession();
		
		
        // HQL query to check user by email and password
		String hql="FROM User WHERE email=:email AND password=:password";
		Query<User> query=session.createQuery(hql ,User.class);
		
		   // Set parameters to prevent SQL injection
		query.setParameter("email", email);
		query.setParameter("password", password);
		
		 // Execute query
		List<User> users=query.list();
		
		
        // If user exists, return the first User object

		if(users!=null && !users.isEmpty()) {
			return users.get(0);
		}
		// If no match found, return null
		return null;
	}
		
}
