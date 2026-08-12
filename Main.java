package com.student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        int choice;

        do {

            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Students");
            System.out.println("5. Search Student by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Course: ");
                String course = sc.nextLine();

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                Student student = new Student(id, name, age, course, marks);

                dao.insertStudent(student);

                break;

            case 2:

                System.out.print("Enter Student ID to Update: ");
                id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Name: ");
                name = sc.nextLine();

                System.out.print("Enter New Age: ");
                age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Course: ");
                course = sc.nextLine();

                System.out.print("Enter New Marks: ");
                marks = sc.nextInt();

                student = new Student(id, name, age, course, marks);

                dao.updateStudent(student);

                break;

            case 3:

                System.out.print("Enter Student ID to Delete: ");
                id = sc.nextInt();

                dao.deleteStudent(id);

                break;

            case 4:

                dao.viewStudents();

                break;

            case 5:

                System.out.print("Enter Student ID: ");
                id = sc.nextInt();

                dao.searchStudent(id);

                break;

            case 6:

                System.out.println("Thank You!");

                break;

            default:

                System.out.println("Invalid Choice");

            }

        } while (choice != 6);

        sc.close();
    }
}