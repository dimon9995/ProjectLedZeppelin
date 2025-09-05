package com.javarush.lesson10;

import com.javarush.lesson09.SessionCreator;
import org.hibernate.Session;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SessionCreatorTest {

    @Test
    void getSession() {
        SessionCreator sessionCreator = new SessionCreator();
        Session session = sessionCreator.getSession();
        assertNotNull(session);
        session.close();
        sessionCreator.close();
    }
}