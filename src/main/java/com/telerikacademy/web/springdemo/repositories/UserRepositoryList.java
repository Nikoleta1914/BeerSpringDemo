package com.telerikacademy.web.springdemo.repositories;

import com.telerikacademy.web.springdemo.exceptions.EntityNotFoundException;
import com.telerikacademy.web.springdemo.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
//@Repository
public class UserRepositoryList implements UserRepository{

    private final List<User> users;

    public UserRepositoryList() {
        users = new ArrayList<>();
        users.add(new User(1, "Pesho", true));
        users.add(new User(2, "Vladi", false));
        users.add(new User(3, "Nia", false));
    }

    @Override
    public List<User> getAll() {
        return new ArrayList<>(users);
    }

    @Override
    public User getById(int id) {
        return getAll().stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("User", id));

    }

    @Override
    public User getByUsername(String username) {
        return getAll().stream()
                .filter(user1 -> user1.getUsername().equals(username))
                        .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Username","username", username));
    }
}
