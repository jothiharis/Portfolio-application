// Example: CustomUser.java
package com.portfolio.model;

import com.portfolio.model.User; // Your JPA Entity
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.Collection;
import java.util.Collections;

public class CustomUser implements UserDetails {

    private final User user;

    // ⭐ Constructor for mapping your entity
    public CustomUser(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends SimpleGrantedAuthority> getAuthorities() {
        // You'll need to map roles/permissions here. For simplicity:
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return user.getPassword(); // Assuming your User entity has getPassword()
    }

    @Override
    public String getUsername() {
        return user.getUsername(); // Assuming your User entity has getUsername()
    }
    // Implement all remaining required methods (isAccountNonExpired, isEnabled, etc.)
    // ...
}