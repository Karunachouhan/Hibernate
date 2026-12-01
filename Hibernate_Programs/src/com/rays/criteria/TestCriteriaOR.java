package com.rays.criteria;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

import com.rays.dto.UserDTO;

public class TestCriteriaOR {
   
	public static void main(String[] args) {
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		
		Session session = sf.openSession();
		
		Criteria criteria = session.createCriteria(UserDTO.class);
		
		criteria.add(Restrictions.or(Restrictions.like("firstName", "K%"), Restrictions.like("lastName", "C%")));
		
		List<UserDTO> list = criteria.list();
		
		Iterator<UserDTO> it = list.iterator();
		
		while(it.hasNext()) {
		UserDTO dto = it.next();
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
		}
		
		session.close();
	}
}
