package com.ak.studentmanagementsystem;

import java.sql.Date;

import com.ak.studentmamagement.service.StudentService;
import com.ak.studentmanagement.model.Student;
import com.ak.studentmanagement.util.InputUtil;

public class MainApp {

    public static void main(String[] args) throws Exception {

        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Email");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = InputUtil.sc.nextInt();

            switch (choice) {

                case 1:
                    Student s = new Student();
                    System.out.print("Student ID: ");
                    s.setStudentId(InputUtil.sc.next());
                    System.out.print("First Name: ");
                    s.setFirstName(InputUtil.sc.next());
                    System.out.print("Last Name: ");
                    s.setLastName(InputUtil.sc.next());
                    System.out.print("Email: ");
                    s.setEmail(InputUtil.sc.next());
                    System.out.print("Department: ");
                    s.setDepartment(InputUtil.sc.next());

                    s.setEnrollmentDate(Date.valueOf("2024-06-01"));

                    service.addStudent(s);
                    break;

                case 2:
                    service.getAllStudents().forEach(st ->
                        System.out.println(st.getId() + " " + st.getFirstName() + " " + st.getEmail())
                    );
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = InputUtil.sc.nextInt();
                    System.out.print("New Email: ");
                    String email = InputUtil.sc.next();
                    service.updateEmail(id, email);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    service.deleteStudent(InputUtil.sc.nextInt());
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
