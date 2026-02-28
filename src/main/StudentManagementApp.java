package main;

import dao.*;
import model.Student;
import exception.InvalidStudentDataException;

import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {

    private static void validateStudent(Student student)
            throws InvalidStudentDataException {

        if (student.getName() == null ||
                student.getName().isEmpty() ||
                student.getName().matches(".*\\d.*")) {
            throw new InvalidStudentDataException("Invalid Name!");
        }

        if (!student.getEmail().contains("@")) {
            throw new InvalidStudentDataException("Invalid Email!");
        }

        if (student.getAge() <= 0) {
            throw new InvalidStudentDataException("Age must be positive!");
        }

        if (!student.getMobile().matches("\\d{10}")) {
            throw new InvalidStudentDataException("Mobile must have exactly 10 digits!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Runtime Polymorphism
        StudentDAO dao = new PostgresStudentDAO();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Mobile: ");
                        String mobile = sc.nextLine();

                        Student student =
                                new Student(name, age, email, mobile);

                        validateStudent(student);
                        dao.addStudent(student);
                        break;

                    case 2:
                        List<Student> students = dao.getAllStudents();
                        for (Student s : students) {
                            System.out.println(
                                    s.getId() + " | " +
                                            s.getName() + " | " +
                                            s.getAge() + " | " +
                                            s.getEmail() + " | " +
                                            s.getMobile()
                            );
                        }
                        break;

                    case 3:
                        sc.nextLine();

                        System.out.print("Enter Mobile Number: ");
                        String updateMobile = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String updateEmail = sc.nextLine();

                        Student updated = new Student();
                        updated.setMobile(updateMobile);
                        updated.setEmail(updateEmail);

                        dao.updateStudent(updated);
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int deleteId = sc.nextInt();
                        dao.deleteStudent(deleteId);
                        break;

                    case 5:
                        System.out.println("Exiting ... Thank you");
                        System.exit(0);
                }

            } catch (InvalidStudentDataException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }
}
