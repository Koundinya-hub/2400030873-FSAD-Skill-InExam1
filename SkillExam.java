package com.klef.fsad.exam;

import jakarta.persistence.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

@Entity
@Table(name="delivery")
class Delivery
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private Date date;
    private String status;
    private String address;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

public class ClientDemo
{
    public static void main(String[] args)
    {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Delivery.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // Insert Record
        Transaction tx = session.beginTransaction();

        Delivery d = new Delivery();
        d.setName("Amazon Package");
        d.setDate(new Date());
        d.setStatus("Delivered");
        d.setAddress("Hyderabad");

        session.save(d);

        tx.commit();
        System.out.println("Delivery Record Inserted");

        // Delete Record using HQL
        Transaction tx2 = session.beginTransaction();

        String hql = "delete from Delivery where id=?1";

        Query q = session.createQuery(hql);
        q.setParameter(1,1);

        int result = q.executeUpdate();

        tx2.commit();

        System.out.println("Deleted Records = " + result);

        session.close();
        sf.close();
    }
}
```
