package Studentms;

public class Student {

    private String name;
    private int id;
    private int marks;

    public Student() {}

    // Parameterized constructor
    public Student(String name, int id, int marks) {
        this.name = name;
        this.id = id;
        setMarks(marks);
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setMarks(int marks) {
        if (marks < 0) {
            this.marks = 0;
        } else if (marks > 100) {
            this.marks = 100;
        } else {
            this.marks = marks;
        }
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getMarks() {
        return marks;
    }

    public String calculateGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 35) return "D";
        else return "Fail";
    }

    public void displayData() {
        System.out.println(this.toString());
    }

    public String toString() {
        return "Name: " + name +
               ", ID: " + id +
               ", Marks: " + marks +
               ", Grade: " + calculateGrade();
    }
}