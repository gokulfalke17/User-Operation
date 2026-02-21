package com.demo.service;

import com.demo.entity.User;

import java.util.List;

public interface IUserService {

    public User createUser(User user);
    public List<User> getAllUsers();
    public User getUserById(String custId);
}
