package com.manish;


public class Student {

    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    // Grade calculation
    public String calculateGrade() {

        if (marks >= 90) {
            return "A+";
        } 
        else if (marks >= 80) {
            return "A";
        } 
        else if (marks >= 70) {
            return "B";
        } 
        else if (marks >= 60) {
            return "C";
        } 
        else if (marks >= 40) {
            return "D";
        } 
        else {
            return "F";
        }
    }

    // Pass or Fail
    public String getResult() {

        if (marks >= 40) {
            return "PASS";
        } 
        else {
            return "FAIL";
        }
    }

    public void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("Result: " + getResult());
        System.out.println("----------------------");
    }
}
