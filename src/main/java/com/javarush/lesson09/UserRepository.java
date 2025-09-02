package com.javarush.lesson09;

import com.javarush.khmelov.entity.User;
import com.javarush.khmelov.repository.Repository;
import lombok.AllArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

@AllArgsConstructor
public class UserRepository implements Repository<User> {

    private final SessionCreator sessionCreator;

    @Override
    public Collection<User> getAll() {
        //HQL
        return List.of();
    }

    @Override
    public Stream<User> find(User pattern) {
        //CriteriaAPI
        return Stream.empty();
    }

    @Override
    public User get(long id) {
        Session session = sessionCreator.getSession();
        Transaction transaction= session.beginTransaction();
        try (session) {
            User user = session.find(User.class, 1);
            transaction.commit();
            return user;
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(User entity) {
        Session session = sessionCreator.getSession();
        Transaction transaction= session.beginTransaction();
        try (session) {
            session.persist(entity);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(User entity) {
        Session session = sessionCreator.getSession();
        Transaction transaction= session.beginTransaction();
        try (session) {
            session.merge(entity);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(User entity) {
        Session session = sessionCreator.getSession();
        Transaction transaction= session.beginTransaction();
        try (session) {
            session.merge(entity);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
    }
}
