package com.javarush.lesson10;

import com.javarush.khmelov.entity.User;
import com.javarush.lesson09.SessionCreator;
import lombok.AllArgsConstructor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

@AllArgsConstructor
public class HqlDemoRepo {

    private final SessionCreator sessionCreator;

    public List<User> getAllUsers() {
        Session session = sessionCreator.getSession();
        Transaction transaction = session.beginTransaction();
        try (session) {
            Query<User> query = session.createNamedQuery(User.ALL_USERS, User.class);
            List<User> users = query.getResultList();
            transaction.commit();
            return users;
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    public List<User> getAllUsers(long minId, long maxId) {
        Session session = sessionCreator.getSession();
        Transaction transaction = session.beginTransaction();
        try (session) {
            Query<User> query = session.createNamedQuery(User.BETWEEN_MIN_AND_MAX_ID, User.class);
            query.setParameter("minId", minId);
            query.setParameter("maxId", maxId);
            List<User> users = query.getResultList();
            transaction.commit();
            return users;
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
    }
}