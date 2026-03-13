package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Insert records using persistent object
        Booking b1 = new Booking(101, "Vaibhavi", "2026-03-13", "Confirmed");
        Booking b2 = new Booking(102, "Bhargav", "2026-03-14", "Pending");

        session.save(b1);
        session.save(b2);

        tx.commit();

        // HQL Query without WHERE clause
        Query<Booking> query = session.createQuery("from Booking", Booking.class);

        List<Booking> bookings = query.list();

        System.out.println("Booking Records:");

        for (Booking b : bookings) {
            System.out.println(
                    b.getId() + " " +
                            b.getName() + " " +
                            b.getDate() + " " +
                            b.getStatus()
            );
        }

        session.close();
        factory.close();
    }
}