package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // INSERT
        session.beginTransaction();

        Product p = new Product();
        p.setName("Mobile");
        p.setDescription("Samsung");
        p.setDate(new Date());
        p.setStatus("Available");

        session.save(p);

        session.getTransaction().commit();

        // UPDATE (example)
        session.beginTransaction();

        Product p2 = session.get(Product.class, 1); // ID = 1
        if (p2 != null) {
            p2.setStatus("Sold");
            session.update(p2);
        }

        session.getTransaction().commit();

        session.close();

        System.out.println("Insert & Update Done");
    }
}