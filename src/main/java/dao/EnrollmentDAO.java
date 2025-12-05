package dao;

import models.Enrollment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EnrollmentDAO {
    Connection conn = DBUtil.getConnection();

    public void enrollStudent(Enrollment en){
        String query = "INSERT INTO enrollments (enroll_id, studid, course_id, enroll_date) VALUES (?, ?, ?, ?)";

        try(PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setInt(1,en.getEnrollId());
            pstm.setInt(2,en.getStudId());
            pstm.setInt(3,en.getCourseId());
            pstm.setDate(4,en.getEnrollDate());

            int rows= pstm.executeUpdate();
            if (rows>0){
                System.out.println("Data Inserted Sucessfully");
            }
            else
                System.out.println("Data not inserted!!! ");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void viewEnrollments(){
        String query = "SELECT enroll_id, studid, course_id, enroll_date from enrollments";

        try(PreparedStatement pstm = conn.prepareStatement(query)){

            ResultSet rs = pstm.executeQuery();
            while(rs.next()){
                System.out.println(rs.getInt("enroll_id")+" \n"
                        +rs.getInt("stud_id")+" "+rs.getInt("course_id")+" "+rs.getDate("enroll_date"));
            }

        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void viewCourseByStudent(int studid){

        String query= "SELECT c.course_id, c.course_name, c.duration from courses c JOIN enrollments e ON c.course_id = e.course_id WHERE e.studid= ?";
        try (PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setInt(1,studid);
            ResultSet rs =pstm.executeQuery();

            while (rs.next()){
                System.out.println(rs.getInt("course_id")+" "+rs.getString("course_name")+" "
                        +rs.getInt("duration"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void removeEnrollment(int enrollId){
        String query = "DELETE FROM enrollments WHERE enroll_id=?";

        try (PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setInt(1,enrollId);
            int rows= pstm.executeUpdate();

            if (rows>0){
                System.out.println("Data Deleted Sucessfully");
            }
            else
                System.out.println("Enrollment ID not found!!! ");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

}
