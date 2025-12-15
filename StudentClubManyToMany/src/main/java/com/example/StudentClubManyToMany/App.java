package com.example.StudentClubManyToMany;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
       public static void main(String[] args) {
           Students s1 = new Students("ramu","ramu@gmail.com");
           Students s2 = new Students("samu","samu@gmail.com");
           Students s3 = new Students("raja","raja@gmail.com");
           Students s4 = new Students("jeetendra","jeetendra@gmail.com");
           
          Club c1 = new Club("NccClub");
          Club c2 = new Club("DanceClub");
          Club c3 = new Club("SportsClub");
          Club c4 = new Club("CulturalClub");
          
          
			/*
			 * Set<Students> stu= new HashSet(); stu.add(s1); stu.add(s2); stu.add(s3);
			 * stu.add(s4);
			 * 
			 */
          
          
          
          SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
          Session session = factory.openSession();
          
          Transaction transaction = session.beginTransaction();
          session.persist(c1);
          session.persist(c2);
          session.persist(s1);
          session.persist(s2);
          
          transaction.commit();
          session.close();
          factory.close();
          
       
    }
}
