package com.javarush.khmelov.service;

import com.javarush.khmelov.entity.User;
import com.javarush.khmelov.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TxService {

    private final UserRepository userRepository;

    @Transactional
    public User getById(long id) {
        return userRepository.get(id);
    }
}
