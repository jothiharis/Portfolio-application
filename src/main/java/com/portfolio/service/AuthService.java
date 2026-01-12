package com.portfolio.service;

import com.portfolio.model.User;

public interface AuthService {
    String register(User user);
    String login(String email, String password);
}
