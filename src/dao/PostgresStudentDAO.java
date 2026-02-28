package dao;

import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgresStudentDAO implements StudentDAO {

    private final String url = "jdbc:postgresql://localhost:5432/studentdb";
    private final String username = "postgres";
    private final String password = "1234"; 

    private Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(url, username, password);
    }

    @Override
    public void addStudent(Student student) throws Exception {

        String sql = "INSERT INTO student(name, age, email, mobile) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getMobile());

            ps.executeUpdate();
            System.out.println("Student added successfully.");
        }
    }

    @Override
    public List<Student> getAllStudents() throws Exception {

        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("mobile")
                );
                list.add(s);
            }
        }

        return list;
    }

    @Override
    public void updateStudent(Student student) throws Exception {

        String sql = "UPDATE student SET email=? WHERE mobile=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getEmail());   // new email
            ps.setString(2, student.getMobile());  // mobile to match

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Email updated successfully.");
            else
                System.out.println("No student found with given mobile number.");
        }
    }

    @Override
    public void deleteStudent(int id) throws Exception {

        String sql = "DELETE FROM student WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted successfully.");
        }
    }
}
