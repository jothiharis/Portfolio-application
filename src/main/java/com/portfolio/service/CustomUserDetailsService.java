// Example: CustomUserDetailsService.java
package com.portfolio.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.portfolio.model.CustomUser; // Your UserDetails wrapper
import com.portfolio.model.User;      // Your JPA User Entity
import com.portfolio.repository.UserRepository; // ⭐ Import your standard JPA Repository

@Service
public class CustomUserDetailsService implements UserDetailsService {

    // ⭐ 1. Inject your standard UserRepository
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ⭐ 2. Implement ONLY the standard method using String username
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        // ⭐ 3. Use your standard UserRepository to find the User entity
        User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        
        // ⭐ 4. Wrap the JPA entity in your CustomUser (which implements UserDetails)
        return new CustomUser(user);
    }
}