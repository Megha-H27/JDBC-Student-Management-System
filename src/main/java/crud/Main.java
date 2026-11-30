package crud;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        int choice;

        do {

            System.out.println("\n STUDENT MANAGEMENT SYSTEM ");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Email: ");
                String email = sc.next();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();

                Student s = new Student(0, name, email, age);

                dao.addStudent(s);

                break;

            case 2:

                dao.displayStudents();

                break;

            case 3:

                System.out.print("Enter Student ID: ");
                int updateId = sc.nextInt();

                System.out.print("Enter New Name: ");
                String newName = sc.next();

                System.out.print("Enter New Email: ");
                String newEmail = sc.next();

                System.out.print("Enter New Age: ");
                int newAge = sc.nextInt();

                Student s1 = new Student(
                        updateId,
                        newName,
                        newEmail,
                        newAge
                );

                dao.updateStudent(s1);

                break;

            case 4:

                System.out.print("Enter Student ID to delete: ");
                int deleteId = sc.nextInt();

                dao.deleteStudent(deleteId);

                break;

            case 5:

                System.out.println("Thank you for using Student Management System!");

                break;

            default:

                System.out.println("Invalid choice! Try again.");

            }

        } while (choice != 5);

        sc.close();
    }
}