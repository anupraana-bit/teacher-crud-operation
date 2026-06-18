package com.student;

import java.sql.Timestamp;

/**
 * Student model class representing a row in the students table.
 */
public class Student {

    private int id;
    private String fullName;
    private String email;
    private String address;
    private String phoneNumber;
    private Timestamp createdAt;

    // --- Constructors ---

    public Student() {}

    // Used when inserting (no id or createdAt yet)
    public Student(String fullName, String email, String address, String phoneNumber) {
        this.fullName    = fullName;
        this.email       = email;
        this.address     = address;
        this.phoneNumber = phoneNumber;
    }

    // Full constructor (used when reading from DB)
    public Student(int id, String fullName, String email,
                   String address, String phoneNumber, Timestamp createdAt) {
        this.id          = id;
        this.fullName    = fullName;
        this.email       = email;
        this.address     = address;
        this.phoneNumber = phoneNumber;
        this.createdAt   = createdAt;
    }

    // --- Getters & Setters ---

    public int getId()                    { return id; }
    public void setId(int id)             { this.id = id; }

    public String getFullName()           { return fullName; }
    public void setFullName(String n)     { this.fullName = n; }

    public String getEmail()              { return email; }
    public void setEmail(String e)        { this.email = e; }

    public String getAddress()            { return address; }
    public void setAddress(String a)      { this.address = a; }

    public String getPhoneNumber()        { return phoneNumber; }
    public void setPhoneNumber(String p)  { this.phoneNumber = p; }

    public Timestamp getCreatedAt()       { return createdAt; }
    public void setCreatedAt(Timestamp t) { this.createdAt = t; }

    @Override
    public String toString() {
        return "+-----------------------------------------+\n" +
                "  ID          : " + id          + "\n" +
                "  Full Name   : " + fullName    + "\n" +
                "  Email       : " + email       + "\n" +
                "  Address     : " + address     + "\n" +
                "  Phone       : " + phoneNumber + "\n" +
                "  Created At  : " + createdAt   + "\n" +
                "+-----------------------------------------+";
    }
}