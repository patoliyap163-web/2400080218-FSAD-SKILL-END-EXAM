package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import java.util.Date;

@Component
@Transactional
public class ClientDemo implements CommandLineRunner
{
 @PersistenceContext
 private EntityManager em;

 @Override
 public void run(String... args) throws Exception 
 {
  // Insert
  Ticket t = new Ticket("Parth", new Date(), "BOOKED");
  em.persist(t);

  // HQL Update
  Query q = em.createQuery("update Ticket set name=?1, status=?2 where id=?3");
  q.setParameter(1, "NewName");
  q.setParameter(2, "CANCELLED");
  q.setParameter(3, 1);

  int rows = q.executeUpdate();
  System.out.println("Rows Updated: " + rows);
 }
}