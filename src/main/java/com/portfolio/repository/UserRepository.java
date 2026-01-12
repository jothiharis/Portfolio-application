// Example: UserRepository.java (Assuming your user entity is called 'User')
package com.portfolio.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.portfolio.model.User; // Adjust package to your User entity location

public interface UserRepository extends JpaRepository<User, Long> {
    
    // ⭐ Add this method to allow fetching by username/email
    Optional<User> findByUsername(String username);
    
    // OR if you use email as the identifier:
    // Optional<User> findByEmail(String email);
}