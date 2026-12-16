package org.example;

public class Main {
     public static void main(String[] args) {
         Student s1 = new Student("Aruzhan Ten", "260102", "Computer Science");
         Student s2 = new Student("Adel Abraimova", "260101", "Big Data Analysis");
         Student s3 = new Student("Damilya Madyarova", "260202", "Software Engineering");
         Student s4 = new Student("Timur Plotnikov", "260303", "Cybersecurity");
         Student s5 = new Student("Sofiya Sinelnikova", "260404", "Media Technologies");

         s1.updateGPA(3.20);
         s1.addCredits(15);

         s2.updateGPA(3.92);
         s2.addCredits(18);

         s3.updateGPA(3.85);
         s3.addCredits(25);

         s4.updateGPA(2.90);
         s4.addCredits(12);

         s5.updateGPA(3.20);
         s5.addCredits(20);

         System.out.println("=== Students ===");
         System.out.println(s1);
         System.out.println(s2);
         System.out.println(s3);
         System.out.println(s4);
         System.out.println(s5);

         Course oopCourse = new Course("Object-Oriented Programming", "Aidana Aidynkyzy", 5);
         oopCourse.addStudent(s1, 0);
         oopCourse.addStudent(s2, 1);
         oopCourse.addStudent(s3, 2);
         oopCourse.addStudent(s4, 3);
         oopCourse.addStudent(s5, 4);

         oopCourse.addStudent(s1, 10);

         System.out.println("\n=== Course Summary ===");
         System.out.println(oopCourse);
         System.out.printf("Course Average GPA: %.2f%n", oopCourse.courseAverageGPA());
         System.out.println("Highest Credit Student: " + oopCourse.highestCreditStudent());

         Student[] allStudents = {s1, s2, s3, s4, s5};
         System.out.println("\n=== Array Statistics (5+ Students) ===");
         System.out.println("Top GPA Student: " + getTopStudent(allStudents));
         System.out.println("Honors Students Count (GPA >= 3.5): " + countHonors(allStudents));
         System.out.println("Total Credits Earned: " + totalCredits(allStudents));
     }
     public static Student getTopStudent(Student[] arr) {
         if (arr == null || arr.length == 0) {
             return null;
         }
         Student top = null;
         for (Student s : arr) {
             if (s != null) {
                 if (top == null || s.getGpa() > top.getGpa()) {
                     top = s;
                 }
             }
         }
         return top;
     }
     public static int countHonors(Student[] arr) {
         if (arr == null) {
             return 0;
         }
         int count = 0;
         for (Student s : arr) {
             if (s != null && s.isHonors()) {
                 count ++;
             }
         }
         return count;
     }
     public static int totalCredits(Student[] arr) {
         if (arr == null) {
             return 0;
         }
         int total = 0;
         for (Student s : arr) {
             if(s != null) {
                 total += s.getCredits();
             }
         }
         return total;
     }
}