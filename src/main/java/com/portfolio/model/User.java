// User.java in com.portfolio.model package
package com.portfolio.model;
// ⭐ 1. Must have the @Entity annotation
import jakarta.persistence.Entity; // Use jakarta.persistence for Spring Boot 3+
import jakarta.persistence.Id;
import jakarta.persistence.Table; // Optional, but good practice

@Entity // ⭐ THIS IS ESSENTIAL for JPA to manage this class
@Table(name = "users") // Good practice, name your table
public class User {

    // ⭐ 2. Must have a primary key field annotated with @Id
    @Id
    // You'll also typically have @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    public String getPassword() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPassword'");
    }

    public String getUsername() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUsername'");
    }

    public void setUsername(String username2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setUsername'");
    }

    public Object getEmail() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEmail'");
    }

    public void setPassword(String password) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPassword'");
    }

    public void setEmail(Object email) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setEmail'");
    }

    public Object getSkills() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSkills'");
    }

    public Object getProjects() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getProjects'");
    }

    public void setSkills(Object skills) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSkills'");
    }

    public void setProjects(Object projects) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setProjects'");
    }
    
    // ... other fields (password, email, etc.)
    
    // ... getters and setters (or use Lombok @Data)
}