/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studenttest;

import java.util.Scanner;

/**
 *
 * @author peter
 */
public class StudentTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Prompt user for student details
        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Enter Student Number: ");
        String studentNumber = input.nextLine();

        System.out.print("Enter Gender: ");
        String gender = input.nextLine();

        System.out.print("Enter Program of Study: ");
        String programOfStudy = input.nextLine();

        // Instantiate Student object
        Student student = new Student(
                firstName,
                lastName,
                studentNumber,
                gender,
                programOfStudy
        );

        // Display student details using getters
        System.out.println("\n--- Student Details ---");
        System.out.println("First Name: " + student.getFirstName());
        System.out.println("Last Name: " + student.getLastName());
        System.out.println("Student Number: " + student.getStudentNumber());
        System.out.println("Gender: " + student.getGender());
        System.out.println("Program of Study: " + student.getProgramOfStudy());

        input.close();
    }
}
