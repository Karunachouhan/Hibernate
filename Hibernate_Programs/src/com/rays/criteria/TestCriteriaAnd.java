package com.rays.criteria;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

import com.rays.dto.UserDTO;

public class TestCriteriaAnd {

	public static void main(String[] args) {

		// Session Factory Interface is used to create object of session in Hibernate
		//configuration is used to read the hibernate configuration 
		//configure() method is used to read the configuration file in Hibernate

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		// Session is used to perform CRUD operations in Hibernate
		//openSession() return the object of session in Hibernate
		
		Session session = sf.openSession();

		// Criteria is used to fetch data from database in Hibernate
        //createCriteria() method is used to create the object of Criteria in Hibernate
		Criteria criteria = session.createCriteria(UserDTO.class);
		
		// Restrictions is used to add conditions in Criteria in Hibernate
		
		criteria.add(Restrictions.like("firstName", "H%"));
		criteria.add(Restrictions.like("lastName", "S%"));

		// Fetching data from database using Criteria in Hibernate
		
		List list = criteria.list();

		Iterator it = list.iterator();

		while (it.hasNext()) {
			UserDTO dto = (UserDTO) it.next();
			System.out.println(dto.getId());
			System.out.println(dto.getFirstName());
			System.out.println(dto.getLastName());
			System.out.println(dto.getLogin());
			System.out.println(dto.getPassword());
		}

		session.close();
	}

}
