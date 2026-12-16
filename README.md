Assignment 1: Object-Oriented Student Management System

1. Project Overview
This project is a Java console application for managing students and courses. It demonstrates how classes, objects, encapsulation, composition, arrays, loops, and conditional statements work.
2. Class Descriptions
Student: Stores private fields ('name', 'is', 'major', 'gpa', 'credits'), initializes 'gpa = 0.0' and 'credits = 0' in the constructor, provides getters/setters and 'addCredits', 'updateGPA', 'isHonors', anа дd formats student info in 'toString()'.
Course: Uses composition by keeping a 'Student[]' array inside a course along with 'courseName' and 'instructor'. Includes 'addStudent', 'courseAverageGPA', 'highestCreditStudent', and 'toString()'.
Main: Creates 'Student' and 'Course' objects, updates GPA and credits, prints results, and runs helper methods('getTopStudent', 'countHonors', 'totalCredits') on an array of five students.
3. Instructions to Compile and Run
Run the program directly in IntelliJ IDEA using 'Main', or compile and run from the terminal (src/main/java):

javac org.example/*.java
java org.example.Main
4. Screenshots
Below is the program output from IntelliJ IDEA
5. Reflection
By completing this assignment, I learned how classes, constructors, private fields, getters/setters, and arrays of objects work in Java. As a beginner, setting up the environment, learning Git and GitHub took extra effort. Encapsulation helps h=keep data safe and predictable, making the code easier to read and maintain.