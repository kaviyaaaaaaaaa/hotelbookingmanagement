
package com.cozyhavenstay.service;

import com.cozyhavenstay.entity.User;
import java.util.List;

public interface UserService {
    User registerUser(User user);
    User getUserById(Long id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    void deleteUser(Long id);
}
