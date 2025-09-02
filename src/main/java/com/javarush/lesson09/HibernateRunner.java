package com.javarush.lesson09;

import com.javarush.khmelov.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class HibernateRunner {

    public static void main(String[] args) {
        SessionCreator sessionCreator = new SessionCreator();
        Session session = sessionCreator.getSession();
        Transaction transaction= session.beginTransaction();
        try (sessionCreator; session) {
            User user = session.find(User.class, 1);
            System.out.println(user);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }
}
