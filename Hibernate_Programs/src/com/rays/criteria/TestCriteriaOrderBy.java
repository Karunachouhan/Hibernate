package com.rays.criteria;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Order;

import com.rays.dto.UserDTO;

public class TestCriteriaOrderBy {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		Session session = sf.openSession();

		Criteria criteria = session.createCriteria(UserDTO.class);

		//criteria.addOrder(Order.asc("id")); // used to sort the data in ascending order based on the column name

		criteria.addOrder(Order.desc("firstName")); // used to sort the data in descending order based on the column
													// name

		List<UserDTO> list = criteria.list();

		Iterator<UserDTO> it = list.iterator();

		while (it.hasNext()) {
			UserDTO dto = it.next();
			System.out.println(dto.getId());
			System.out.println(dto.getFirstName());
			System.out.println(dto.getLastName());
			System.out.println(dto.getLogin());
			System.out.println(dto.getPassword());
			System.out.println("-----------------------------------");
		}

		session.close();
	}

}
