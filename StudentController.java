package com.codegnan.controller;

import java.util.List;

import com.codegnan.Exception.StudentNotFoundException;
import com.codegnan.model.Student;
import com.codegnan.service.StudentService;
import com.codegnan.service.StudentServiceImpl;

public class StudentController {

    public static void main(String[] args) {

        // Create Service object
        StudentService service = new StudentServiceImpl();

        // Adding Students
        service.addStudent(new Student(1, "Aarav", "10th", 88.5));
        service.addStudent(new Student(2, "Meera", "9th", 92.0));
        service.addStudent(new Student(3, "Ravi", "8th", 76.4));
        service.addStudent(new Student(4, "Nisha", "7th", 95.0));
        service.addStudent(new Student(5, "Vikram", "6th", 80.0));

        System.out.println("All Students:");
        List<Student> students = service.getAllStudents();
        for (Student s : students) {
            System.out.println(s);
        }

        // Find student by ID
        System.out.println("\nGet Student By ID: 2");
        try {
            Student student = service.getStudent(2);
            System.out.println(student);
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // Update a student
        System.out.println("\nUpdate Student with ID 3");
        try {
            Student updatedStudent = service.updateStudent(new Student(3, "Ravi Kumar", "8th", 82.5));
            System.out.println("Updated Successfully: " + updatedStudent);
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // Delete a student
        System.out.println("/nDelete Student with ID 1");
        try {
            service.deleteStudent(1);
            System.out.println("Student deleted successfully.");
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // Show all students after operations
        System.out.println("\nStudents After All Operations:");
        List<Student> updatedList = service.getAllStudents();
        for (Student s : updatedList) {
            System.out.println(s);
        }
    }
}



