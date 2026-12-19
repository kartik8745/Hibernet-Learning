package org.example.model;

import jakarta.persistence.*;

@Entity
@Table (name ="student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id ;
    @Column(name="stu_name")
    private  String name ;
    private  String email;
    private int age ;
    private String contact;

    public Student(){ }

    public int getId() {
        return id;
    }

    public Student(String name, String email, int age, String contact) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.contact = contact;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
