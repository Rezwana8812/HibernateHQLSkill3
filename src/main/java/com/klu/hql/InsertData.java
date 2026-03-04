package com.klu.hql;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertData {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 55000, 10));
        session.save(new Product("Mouse", "Electronics", 500, 50));
        session.save(new Product("Keyboard", "Electronics", 1500, 30));
        session.save(new Product("Chair", "Furniture", 3000, 5));
        session.save(new Product("Pen", "Stationery", 20, 200));

        tx.commit();
        session.close();

        System.out.println("Data Inserted Successfully!");
    }
}