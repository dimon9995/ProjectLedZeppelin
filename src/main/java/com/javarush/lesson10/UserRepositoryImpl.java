package com.javarush.lesson10;

import com.javarush.khmelov.entity.User;
import com.javarush.khmelov.repository.Repository;
import com.javarush.lesson09.SessionCreator;
import jakarta.persistence.Transient;
import jakarta.persistence.criteria.Predicate;
import lombok.AllArgsConstructor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaQuery;
import org.hibernate.query.criteria.JpaPredicate;
import org.hibernate.query.criteria.JpaRoot;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

@AllArgsConstructor
public class UserRepositoryImpl implements Repository<User> {

    private final SessionCreator sessionCreator;

    @Override
    public Collection<User> getAll() {
        Session session = sessionCreator.getSession();
        Transaction transaction= session.beginTransaction();
        try (session) {
            List<User> list = session
                    .createNamedQuery(User.ALL_USERS, User.class)
                    .list();
            transaction.commit();
            return list;
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
    }


    @Override
    public Stream<User> find(User pattern) {
        Session session = sessionCreator.getSession();
        Transaction transaction= session.beginTransaction();
        try (session) {
            /* session->cb->cq->root
             * c <- filter fields and add cb.equals(root.get(name), value)
             * cq.select(root).where(predicates);
             * result <- session.createQuery(cq).list(); */

            HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            JpaCriteriaQuery<User> query = criteriaBuilder.createQuery(User.class);
            JpaRoot<User> root = query.from(User.class);
            query.select(root);
            List<Predicate> predicates = new ArrayList<>();
            Field[] declaredFields = pattern.getClass().getDeclaredFields();
            for (Field declaredField : declaredFields) {
                int modifiers = declaredField.getModifiers();
                if (!Modifier.isStatic(modifiers) && declaredField.trySetAccessible()){
                    String name = declaredField.getName();
                    Object value = declaredField.get(pattern);
                    if (value != null && !declaredField.isAnnotationPresent(Transient.class)) {
                        predicates.add(criteriaBuilder.equal(root.get(name), value));
                    }
                }
            }
            query.where(predicates.toArray(new Predicate[0]));
            List<User> list = session.createQuery(query).list();
            transaction.commit();
            return list.stream();
        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        }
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
