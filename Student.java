/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studenttest;

/**
 *
 * @author peter
 */
public class Student {

    // Instance variables (private)
    private String firstName;
    private String lastName;
    private String studentNumber;
    private String gender;
    private String programOfStudy;

    // Constructor
    public Student(String firstName, String lastName, String studentNumber,
                   String gender, String programOfStudy) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentNumber = studentNumber;
        this.gender = gender;
        this.programOfStudy = programOfStudy;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setProgramOfStudy(String programOfStudy) {
        this.programOfStudy = programOfStudy;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getGender() {
        return gender;
    }

    public String getProgramOfStudy() {
        return programOfStudy;
    }
}