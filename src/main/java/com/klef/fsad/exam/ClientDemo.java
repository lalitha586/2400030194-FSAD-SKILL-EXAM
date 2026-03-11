package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
public static void main(String[] args)
{

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

// Insert record
Service s = new Service();
s.setId(101);
s.setName("Network Service");
s.setDate("2025-03-10");
s.setStatus("Pending");

session.save(s);
tx.commit();

System.out.println("Record Inserted");

// HQL Update
session.beginTransaction();

String hql="update Service set name=:name,status=:status where id=:id";

Query<?> q=session.createQuery(hql);

q.setParameter("name","System Maintenance");
q.setParameter("status","Completed");
q.setParameter("id",101);

q.executeUpdate();

session.getTransaction().commit();

System.out.println("Record Updated");

session.close();
}
}