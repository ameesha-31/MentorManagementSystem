package com.mentor.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "mentor")
public class Mentor {

    @Id
    @Column(name = "mentor_id")
    private int id;

    @Column(name = "mentor_name")
    private String name;

    @Column(name = "mentor_email")
    private String email;

    // Required by Hibernate
    public Mentor() {}

    public Mentor(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
