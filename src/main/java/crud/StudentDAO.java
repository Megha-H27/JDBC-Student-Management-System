
package crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // INSERT student
    public void addStudent(Student s) {

        try {
            Connection c = DBConnection.getConnection();

            String sql = "INSERT INTO students(name, email, age) VALUES (?, ?, ?)";

            PreparedStatement ps = c.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());

            ps.executeUpdate();

            System.out.println("Student added successfully!");

            ps.close();
            c.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DISPLAY all students
    public void displayStudents() {

        try {
            Connection c = DBConnection.getConnection();

            String sql = "SELECT * FROM students";

            PreparedStatement ps = c.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Age: " + rs.getInt("age"));

                System.out.println("--------------------");
            }

            rs.close();
            ps.close();
            c.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE student
    public void updateStudent(Student s) {

        try {
            Connection c = DBConnection.getConnection();

            String sql = "UPDATE students SET name=?, email=?, age=? WHERE id=?";

            PreparedStatement ps = c.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.setInt(4, s.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student ID not found!");
            }

            ps.close();
            c.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE student
    public void deleteStudent(int id) {

        try {
            Connection c = DBConnection.getConnection();

            String sql = "DELETE FROM students WHERE id=?";

            PreparedStatement ps = c.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student ID not found!");
            }

            ps.close();
            c.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
