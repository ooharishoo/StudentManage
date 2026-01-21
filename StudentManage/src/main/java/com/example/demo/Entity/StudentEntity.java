package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
 public class StudentEntity {

     @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
     private String mobile;
     private String stack;
      private String joinedOn;
    private String endingOn;
        private String status;

    public StudentEntity() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
  
    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getStack() {
        return stack;
    }

    public void setStack(String stack) {
        this.stack = stack;
    }

    public String getJoinedOn() {
        return joinedOn;
    }

    public void setJoinedOn(String joinedOn) {
        this.joinedOn = joinedOn;
    }

    public String getEndingOn() {
        return endingOn;
    }

    public void setEndingOn(String endingOn) {
        this.endingOn = endingOn;
    }

    public String getStatus() {
        return status;
    }
  
    public void setStatus(String status) {
        this.status = status;
    }
}