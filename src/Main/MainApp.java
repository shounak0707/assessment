package Main;

import dao.StudentDAO;
import dao.impl.MySQLStudentDAO;
import model.Student;
import exception.InvalidStudentDataException;

import java.util.*;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

    	
        StudentDAO dao = new MySQLStudentDAO();

     // For Oracle
     //StudentDAO dao1 = new OracleStudentDAO();

        while (true) {
            System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Exit");
            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        Student s = getValidatedStudent();
                        dao.addStudent(s);
                        System.out.println("Student Added");
                        break;

                    case 2:
                        dao.getAllStudents().forEach(System.out::println);
                        break;

                    case 3:
                        Student us = getValidatedStudent();
                        dao.updateStudent(us);
                        System.out.println("Updated");
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        dao.deleteStudent(id);
                        System.out.println("Deleted");
                        break;

                    case 5:
                        System.exit(0);
                }

            } catch (InvalidStudentDataException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    private static Student getValidatedStudent() throws InvalidStudentDataException {

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        if (name.isEmpty() || name.matches("\\d+"))
            throw new InvalidStudentDataException("Invalid Name");

        System.out.print("Email: ");
        String email = sc.nextLine();

        if (!email.contains("@"))
            throw new InvalidStudentDataException("Invalid Email");

        System.out.print("Age: ");
        int age = sc.nextInt();

        if (age <= 0)
            throw new InvalidStudentDataException("Age must be positive");

        System.out.print("Mobile: ");
        String mobile = sc.next();

        if (!mobile.matches("\\d{10}"))
            throw new InvalidStudentDataException("Mobile must be 10 digits");

        return new Student(id, name, email, age, mobile);
    }
}