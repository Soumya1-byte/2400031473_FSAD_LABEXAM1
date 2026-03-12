package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration().configure().addAnnotatedClass(Ticket.class);
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert record
        Ticket t = new Ticket();
        t.setName("soumya mishra");
        t.setDate("12-03-2026");
        t.setStatus("Booked");

        session.save(t);
        tx.commit();

        // HQL Update
        session = sf.openSession();
        tx = session.beginTransaction();

        Query q = session.createQuery("update Ticket set name=?1, status=?2 where id=?3");
        q.setParameter(1,"Arjun");
        q.setParameter(2,"Confirmed");
        q.setParameter(3,1);

        q.executeUpdate();
        tx.commit();

        session.close();
        sf.close();
    }
}