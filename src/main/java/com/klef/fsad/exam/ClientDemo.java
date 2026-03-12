package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String args[])
 {

  Configuration cfg = new Configuration().configure();

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Ticket t = new Ticket();
  t.setName("Train Ticket");
  t.setDate("12-03-2026");
  t.setStatus("Booked");

  session.save(t);

  tx.commit();

  Transaction tx2 = session.beginTransaction();

  String hql = "update Ticket set name=?1, status=?2 where id=?3";

  Query<?> q = session.createQuery(hql);

  q.setParameter(1, "Flight Ticket");
  q.setParameter(2, "Confirmed");
  q.setParameter(3, 1);

  int n = q.executeUpdate();

  System.out.println("Updated Rows = " + n);

  tx2.commit();

  session.close();
  sf.close();

 }
}