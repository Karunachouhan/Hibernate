package com.rays.criteria;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

import com.rays.dto.UserDTO;

public class TestCriteriaMinMax {
    
	public static void main(String[] args) {
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		
		Session session = sf.openSession();
		
		Criteria criteria = session.createCriteria(UserDTO.class);
		
		ProjectionList p = Projections.projectionList();
		
		//p.add(Projections.max("id"));  //used to get the maximum value of the column id in the table
		p.add(Projections.min("id"));  //used to get the minimum value of the column id in the table
		
		criteria.setProjection(p);
		
		List<UserDTO> list = criteria.list();
		
		Iterator<UserDTO> it = list.iterator();
		
		while(it.hasNext()) {
			Object dto = it.next();
			System.out.println(dto);
		}
		
		session.close();
	}
}
