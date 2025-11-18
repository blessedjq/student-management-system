package org.example;

import org.example.dao.StudentDAO;
import org.example.model.Student;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student s1 = new Student(name, email, course);

                    if (dao.addStudent(s1))
                        System.out.println("Student Added Successfully!");
                    else
                        System.out.println("Error Adding Student!");

                    break;

                case 2:
                    System.out.println("\n--- STUDENT LIST ---");
                    List<Student> list = dao.getAllStudents();

                    for (Student s : list) {
                        System.out.println(s.getId() + " | " + s.getName() + " | " + s.getEmail() + " | " + s.getCourse());
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Update: ");
                    int idu = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String nname = sc.nextLine();

                    System.out.print("New Email: ");
                    String nemail = sc.nextLine();

                    System.out.print("New Course: ");
                    String ncourse = sc.nextLine();

                    Student s2 = new Student(idu, nname, nemail, ncourse);

                    if (dao.updateStudent(s2))
                        System.out.println("Student Updated!");
                    else
                        System.out.println("Update Failed!");
                    break;

                case 4:
                    System.out.print("Enter Student ID to Delete: ");
                    int idd = sc.nextInt();

                    if (dao.deleteStudent(idd))
                        System.out.println("Student Deleted!");
                    else
                        System.out.println("Delete Failed!");

                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

