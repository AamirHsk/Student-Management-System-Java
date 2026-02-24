package Studentms;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        System.out.print("How many students do you want to add (max 10)? ");
        int n = sc.nextInt();
        sc.nextLine(); 

        for (int i = 1; i <= n && i <= 10; i++) {
            System.out.println("\nStudent " + i);

            System.out.print("Enter type (1=Normal, 2=School, 3=College): ");
            int type = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Id: ");
            int id = sc.nextInt();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();
            sc.nextLine(); 

            Student s;

            if (type == 2) {
                s = new SchoolStudent(name, id, marks);
            } else if (type == 3) {
                s = new CollegeStudent(name, id, marks);
            } else {
                s = new Student(name, id, marks);
            }

            service.addStudent(s);
        }

        service.displayStudents();
        sc.close();
    }
}