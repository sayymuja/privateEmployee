package com.example.TCSEmployee.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TcsEmployee {
    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto generate primary key increase
    long id;
    private  String name;
    private  String email;
    private  String position;
    private  String status;

    public void setId(long id) {
        this.id = id;
    }
    public long getId() {
        return  id;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return  name;
    }
    public  void setEmail(String email) {
        this.email = email;
    }
    public  String getEmail() {
        return email;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    public String getPosition() {
        return position;
    }
    public  void setStatus(String status) {
        this.status = status;
    }
    public  String getStatus() {
        return  status;
    }

}
