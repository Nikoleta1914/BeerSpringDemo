package com.telerikacademy.web.springdemo.repositories;

import com.telerikacademy.web.springdemo.models.Style;

import java.util.List;

public interface StyleRepository {

    List<Style> get();

    Style get(int id);
}
