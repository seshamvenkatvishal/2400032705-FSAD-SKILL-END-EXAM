package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Movie.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {
            // INSERT
            session.beginTransaction();
            Movie m = new Movie("Inception", new Date(), "RELEASED");
            session.persist(m);
            session.getTransaction().commit();

            System.out.println("Inserted ID: " + m.getId());

            // UPDATE using HQL with positional parameters
            session.beginTransaction();

            String hql = "update Movie set name = ?1, status = ?2 where id = ?3";
            Query query = session.createQuery(hql);
            query.setParameter(1, "Updated Movie");
            query.setParameter(2, "UPDATED");
            query.setParameter(3, m.getId());

            int result = query.executeUpdate();
            System.out.println("Rows updated: " + result);

            session.getTransaction().commit();

            // FETCH updated record
            session.beginTransaction();
            Movie updated = session.get(Movie.class, m.getId());
            System.out.println("Updated Record: " + updated);
            session.getTransaction().commit();

        } finally {
            session.close();
            factory.close();
        }
    }
}
