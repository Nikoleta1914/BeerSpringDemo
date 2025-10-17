package com.telerikacademy.web.springdemo.services;

import com.telerikacademy.web.springdemo.models.User;
import com.telerikacademy.web.springdemo.models.UserDto;

import java.util.List;

public interface UserService {

    List<UserDto> getAll();

    User getById(int id);

    User getByUsername(String username);
}
