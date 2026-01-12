package com.portfolio.model;

import java.util.ArrayList;
import java.util.List;

public class AppUser {
    private String username;
    private String email;
    private List<Project> projects = new ArrayList<>();
    private List<String> skills = new ArrayList<>();

    // Constructors
    public AppUser() {}

    public AppUser(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}
