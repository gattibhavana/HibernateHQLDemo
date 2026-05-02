package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD

        Delivery d = new Delivery(
                101,
                "Bhavana",
                "02-05-2026",
                "Delivered",
                "Hyderabad",
                5000
        );

        session.save(d);

        System.out.println("Record Inserted Successfully");

        // DELETE USING HQL

        Query q = session.createQuery(
                "delete from Delivery where id=?1"
        );

        q.setParameter(1, 101);

        int n = q.executeUpdate();

        System.out.println(n + " Record Deleted");

        tx.commit();

        session.close();
        sf.close();
    }
}