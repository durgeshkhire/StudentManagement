package dao;

import models.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CourseDAO {
    Connection conn = DBUtil.getConnection();


    public void addCourse(Course c){
        String query = "INSERT INTO courses (course_id, course_name, duration) VALUES (?, ?, ?)";

        try(PreparedStatement pstm = conn.prepareStatement(query)) {
            pstm.setInt(1, c.getCourseId());
            pstm.setString(2,c.getName());
            pstm.setInt(3,c.getDuration());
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

    public void updateCourse(Course c){
        String query = "UPDATE COURSES SET course_name=?, duration=? WHERE course_id=?";

        try(PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setString(1,c.getName());
            pstm.setInt(2,c.getDuration());
            pstm.setInt(3,c.getCourseId());

            int rows= pstm.executeUpdate();

            if (rows>0){
                System.out.println("Data Updated Sucessfully");
            }
            else
                System.out.println("Updatation Failed!!! ");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteCourse(int course_id){
        String query = "DELETE FROM COURSES WHERE COURSE_ID=?";
        try (PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setInt(1,course_id);
            int rows= pstm.executeUpdate();

            if (rows>0){
                System.out.println("Data Deleted Sucessfully");
            }
            else
                System.out.println("Student not found!!! ");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Course getCourseById(int course_id){
        String query = "SELECT course_id, course_name, duration FROM COURSES WHERE COURSE_ID=?";

        try (PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setInt(1,course_id);
            ResultSet rs =pstm.executeQuery();

            while (rs.next()){
                return new Course(rs.getInt("course_id"),rs.getString("course_name"),rs.getInt("duration"));
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void getAllCourses(){
        String query = "SELECT course_id, course_name, duration FROM courses";

        try (PreparedStatement pstm = conn.prepareStatement(query)) {
            ResultSet rs =pstm.executeQuery();

            while (rs.next()){
                System.out.println(rs.getInt("course_id")+" "+rs.getString("course_name")+" "
                        +rs.getInt("duration"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
