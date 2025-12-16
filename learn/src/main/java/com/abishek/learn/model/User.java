package com.abishek.learn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name= "users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="user_name", length = 30,nullable =false)
    private String name;
    @Column(name="user_email", unique=true,nullable=false)
    private String email;
    @Column(name="user_password",length=15,nullable=false)
    private String password;
    @Column(name="user_role",nullable=true)
    private String role;

    public User()
    {

    }
    public User(int id, String name, String email, String password, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }


    
    
}
