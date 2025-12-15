package com.abishek.learn.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String password;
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
