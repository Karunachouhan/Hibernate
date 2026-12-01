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

public class TestCriteriaCountAll {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		Session session = sf.openSession();

		Criteria criteria = session.createCriteria(UserDTO.class);

		// ProjectionList is used to fetch specific columns from database in Hibernate

		ProjectionList p = Projections.projectionList();

		// Restrictions = Apply conditions (WHERE).
		// ProjectionList = Select specific columns (SELECT).
		// Criteria = Create the query.

		//p.add(Projections.count("id"));  //count all rows in the table by id
		
		p.add(Projections.rowCount());  //count all rows in the table

		criteria.setProjection(p);

		List<UserDTO> list = criteria.list();

		Iterator<UserDTO> it = list.iterator();

		while (it.hasNext()) {
			Object dto = it.next();
			System.out.println(dto);
		}

		session.close();
	}

}
