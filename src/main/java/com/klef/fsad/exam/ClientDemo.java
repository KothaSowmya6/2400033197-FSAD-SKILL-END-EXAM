package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        // ================= INSERT =================
        session.beginTransaction();

        Inventory inv = new Inventory(
                "Mobile",
                "apple",
                new Date(),
                "Available"
        );

        session.save(inv);

        session.getTransaction().commit();
        System.out.println("Record Inserted Successfully");

        // ================= DELETE NAME/STATUS =================
        session.beginTransaction();

        int id = inv.getId();

        Inventory obj = session.get(Inventory.class, id);

        if(obj != null)
        {
            obj.setName(null);    // delete name
            obj.setStatus(null);  // delete status

            session.update(obj);
            System.out.println("Fields Deleted Successfully");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}