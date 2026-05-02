package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT TWO RECORDS
        Payment p1 = new Payment("Deepika", new Date(), "SUCCESS");
        Payment p2 = new Payment("Navya", new Date(), "PENDING");

        session.save(p1);
        session.save(p2);

        System.out.println("Records Inserted");

        
        Query q = session.createQuery("delete from Payment where id = :pid");
        q.setParameter("pid", 1);
        int deleted = q.executeUpdate();

        System.out.println("Records Deleted = " + deleted);

        tx.commit();
        session.close();
        factory.close();
    }
}