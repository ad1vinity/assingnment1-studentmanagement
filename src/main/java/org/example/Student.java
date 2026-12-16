package org.example;

public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }
    public void setName(String Name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("Invalid name: name can not be empty.");
        }
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        if (id != null && !id.isBlank()) {
            this.id = id;
        } else {
            System.out.println("Invalid ID: ID can not be empty.");
        }
    }
    public String getMajor() {
        return major;
    }
    public void setMajor(String major) {
         if (major != null && !major.isBlank()) {
            this.major = major;
         } else {
             System.out.println("Invalid major: major can not be empty.");
         }
    }

    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        updateGPA(gpa);
    }
    public int getCredits() {
        return credits;
    }
    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Invalid credits: credits can not be negative.");
        }
    }
    public void addCredits(int c) {
        if (c > 0) {
            this.credits += c;
        } else {
            System.out.println("Can not add non-positive credits: " + c);
        }
    }
    public void updateGPA(double newGPA) {
        if (newGPA >= 0.0 && newGPA <= 4.0) {
            this.gpa = newGPA;
        } else {
            System.out.println("Invalid GPA (" + newGPA + "): must be between 0.0 and 4.0.");
        }
    }
    public boolean isHonors() {
        return this.gpa >= 3.5;
    }
    @Override
    public String toString() {
        return String.format(
                "Student{id='%s', name='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
                id, name, major, gpa, credits, isHonors()
        );
    }
}
