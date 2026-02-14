package com.lpu.hibernate;

import com.lpu.hibernate.entity.Student;
import com.lpu.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
       Transaction tx = session.beginTransaction();

        Student s1 = new Student("Amit", 22);
        Student s2 = new Student("Neha", 21);

        session.save(s1);
        session.save(s2);

        tx.commit();
        session.close();

        System.out.println("Data inserted successfully!");
    }
}