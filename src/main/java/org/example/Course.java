package org.example;

public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            System.out.println("Invalid course capacity (" + size + "). Defaulting to size 1.");
            this.students = new Student[1];
        }
    }
    public String getcourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.isBlank()) {
            this.courseName = courseName;
        }
    }
    public String getInstructor() {
        return instructor;
    }
    public void setInstructor(String instructor) {
        if (instructor != null && !instructor.isBlank()) {
            this.instructor = instructor;
        }
    }
    public Student[] getStudents() {
        return students;
    }
    public void addStudent(Student s, int index) {
        if (index< 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of bounds for course '" + courseName + "'.");
            return;
        }
        if (s == null) {
            System.out.println("Error: can not add a null student.");
            return;
        }
        students[index] = s;
    }
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        if  (count == 0) {
            return 0.0;
        }
        return sum / count;
    }
    public Student highestCreditStudent() {
        Student top = null;
        for (Student s : students) {
            if (s!= null) {
                if (top == null || s.getCredits() > top.getCredits()) {
                    top = s;
                }
            }
        }
        return top;
    }
    @Override
    public String toString() {
        int enrolledCount = 0;
        for(Student s : students) {
            if (s != null) {
                enrolledCount++;
            }
        }
        return String.format(
                "Course{name='%s', instructor='%s', enrolled=%d/%d, avgGPA = %.2f}",
                courseName, instructor, enrolledCount, students.length, courseAverageGPA()
        );
    }
}
