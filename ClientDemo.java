package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Ticket t = new Ticket();
        t.setId(1);
        t.setName("Movie Ticket");
        t.setDate("2026-03-11");
        t.setStatus("Booked");

        session.save(t);

        String hql = "update Ticket set name=?0, status=?1 where id=?2";
        Query q = session.createQuery(hql);
        q.setParameter(0,"Updated Ticket");
        q.setParameter(1,"Confirmed");
        q.setParameter(2,1);

        q.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Record inserted and updated successfully");
    }
}
