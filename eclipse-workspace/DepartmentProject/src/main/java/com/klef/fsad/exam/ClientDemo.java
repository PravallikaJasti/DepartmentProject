package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(Department.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        try {

            // INSERT
            Department dept = new Department(
                    "CSE",
                    "Computer Science Department",
                    new Date(),
                    "Active"
            );

            session.beginTransaction();
            session.save(dept);
            session.getTransaction().commit();

            System.out.println("Department inserted successfully");

            // DELETE
            int id = dept.getId();

            session.beginTransaction();
            Department d = session.get(Department.class, id);
            session.delete(d);
            session.getTransaction().commit();

            System.out.println("Department deleted successfully");

        } finally {
            session.close();
            sf.close();
        }
    }
}