package com.tecsacon.Service;

import java.util.Arrays;

//import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tecsacon.Entity.Course;
import com.tecsacon.Entity.Student;

public class StudentService {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SessionFactory fc = new Configuration().configure("config.cfg.xml")
				.addAnnotatedClass(com.tecsacon.Entity.Student.class).addAnnotatedClass(Course.class)
				.buildSessionFactory();

		Session s = null;
		Transaction tx = null;

		try {
			s = fc.getCurrentSession();
			tx = s.beginTransaction();

			Course c1 = new Course();
			c1.setId(105);
			c1.setName("C");
			c1.setDuration(2);
			s.save(c1);

			Course c2 = new Course();
			c2.setId(106);
			c2.setName("C++");
			c2.setDuration(1);
			s.save(c2);

			Student s1 = new Student();
			s1.setName("CHandu");
			s1.setId(3);

			s1.add(c1);
			s1.add(c2);

			//s1.setCourseList(Arrays.asList(c1, c2));
			s.save(s1);

			Student s3 = new Student();
			s3.setName("Durga");
			s3.setId(4);
			s3.add(c1);
			//s3.setCourseList(Arrays.asList(c1));
			s.save(s3);

			Student s2 = s.get(Student.class, 1);
			System.out.println(s2);

			System.out.println();
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
		} finally {

			fc.close();
			s.close();
		}
	}

}
