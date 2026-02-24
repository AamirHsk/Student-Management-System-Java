package Studentms;

public class CollegeStudent extends Student {

    public CollegeStudent() {
        super();
    }

    public CollegeStudent(String name, int id, int marks) {
        super(name, id, marks);
    }

    public String calculateGrade() {
        if (getMarks() >= 90) {
            return "A+";
        }
        return super.calculateGrade();
    }
}