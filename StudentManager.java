import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class StudentManager {

    // Add
    public void addStudent(Student s) {

        String sql = "INSERT INTO students (name, age, branch) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.name);
            ps.setInt(2, s.age);
            ps.setString(3, s.branch);
 
            ps.executeUpdate();
            System.out.println("Student added to DATABASE!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // View
    public void viewStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("branch")
              );
           }

           if (!found) {
            System.out.println("No students found.");
           }

        } catch (Exception e) {
           e.printStackTrace();
        }
  }



    // Search
    public void searchStudent(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("branch")
                );
            } else {
                System.out.println("Student not found.");
              }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Update
    public void updateStudent(int id, String name, int age, String branch) {

        String query = "UPDATE students SET name = ?, age = ?, branch = ? WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, branch);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Delete
    public void deleteStudent(int id) {

        String query = "DELETE FROM students WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}