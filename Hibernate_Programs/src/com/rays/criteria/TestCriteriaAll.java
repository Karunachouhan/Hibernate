package com.rays.criteria;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.rays.dto.UserDTO;

public class TestCriteriaAll {
	
	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		
		Session session = sf.openSession();
		
		Criteria criteria = session.createCriteria(UserDTO.class);
		
		List<UserDTO> list =  criteria.list();
		
		Iterator<UserDTO> it = list.iterator();
		
		while(it.hasNext()) {
		UserDTO dto = (UserDTO)	it.next();
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
		}
		
		session.close();
	}

}
