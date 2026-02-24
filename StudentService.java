package Studentms;

public class StudentService {

    private Student[] students = new Student[10];
    private int count = 0;

    public void addStudent(Student s) {
        if (count < students.length) {
            students[count] = s;
            count++;
        } else {
            System.out.println("Student list is full!");
        }
    }

    public void displayStudents() {
        if (count == 0) {
            System.out.println("No students to display.");
            return;
        }

        System.out.println("\n--- All Students ---");
        for (int i = 0; i < count; i++) {
            System.out.println(students[i]); 
        }
    }
}