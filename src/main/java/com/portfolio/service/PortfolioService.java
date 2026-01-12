package com.portfolio.service;

import com.portfolio.model.User;
import java.util.List;

public interface PortfolioService {

    User createUser(User user);

    User getUserById(Long id);

    List<User> getAllUsers();

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
