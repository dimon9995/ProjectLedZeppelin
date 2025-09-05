package com.javarush.lesson10;

import com.javarush.khmelov.entity.User;
import com.javarush.lesson09.SessionCreator;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class HqlDemoRepoTest {

    private SessionCreator sessionCreator;
    private HqlDemoRepo hqlDemoRepo;

    @BeforeEach
    void setUp() {
        sessionCreator = new SessionCreator();
        hqlDemoRepo = new HqlDemoRepo(sessionCreator);
    }

    @Test
    void getAllUsers() {
        List<User> allUsers = hqlDemoRepo.getAllUsers();
        allUsers.forEach(u->log.info(u.toString()));
        assertFalse(allUsers.isEmpty());
    }

    @Test
    void getAllUsersWithMinAndMaxId() {
        List<User> allUsers = hqlDemoRepo.getAllUsers(1,3);
        allUsers.forEach(u->log.info(u.toString()));
        assertEquals(1, allUsers.size());
    }

    @AfterEach
    void tearDown() {
        sessionCreator.close();
    }
}