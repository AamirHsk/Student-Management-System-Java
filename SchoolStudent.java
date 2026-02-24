package Studentms;

public class SchoolStudent extends Student {

    public SchoolStudent() {
        super();
    }

    public SchoolStudent(String name, int id, int marks) {
        super(name, id, marks);
    }

    public String calculateGrade() {
        if (getMarks() >= 80) {
            return "A+";
        }
        return super.calculateGrade();
    }
}