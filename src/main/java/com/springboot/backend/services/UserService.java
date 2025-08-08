package com.springboot.backend.services;

import java.util.List;
import com.springboot.backend.entities.User;

public interface UserService {
    List<User> findAll();
    User findById(Long id);            // o Optional<User> si prefieres
    User save(User user);
    void deleteById(Long id);
    User update(User user, Long id);
}
