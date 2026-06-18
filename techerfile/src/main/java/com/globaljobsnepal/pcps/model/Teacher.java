package com.globaljobsnepal.pcps.model;

/**
 * -------------------------------------------------------------
 * |   Author      : Himal Rai
 * |   Department  : JAVA
 * |   Company     : DIGI Hub
 * |   Created     : 6/8/2026
 * -------------------------------------------------------------
 */
public class Teacher {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String faculty;
    private String designation;
    private String email;

    public Teacher() {}

    public Teacher(int id, String name, int age, String gender, String faculty, String designation, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.faculty = faculty;
        this.designation = designation;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", faculty='" + faculty + '\'' +
                ", designation='" + designation + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}