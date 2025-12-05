package dao;

import models.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    Connection conn= DBUtil.getConnection();

    public void addStudent(Student s){
        String query = "INSERT INTO STUDENTS (studid, name, email, mobileno) VALUES (?,?,?,?)";

        try(PreparedStatement pstm = conn.prepareStatement(query)) {
            pstm.setInt(1,s.getStudentId());
            pstm.setString(2,s.getStudName());
            pstm.setString(3,s.getEmail());
            pstm.setString(4,s.getMobileno());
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

    public void updateStudent(Student s){

        String query = "UPDATE STUDENTS SET name=?, email=?, mobileno=? WHERE studid=? ";

        try(PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setString(1,s.getStudName());
            pstm.setString(2,s.getEmail());
            pstm.setString(3,s.getMobileno());
            pstm.setInt(4,s.getStudentId());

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

    public void deleteStudent(int studid){
        String query = "DELETE FROM STUDENTS WHERE STUDID=?";
        try (PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setInt(1,studid);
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

    public Student getStudentById(int studid) throws SQLException{
        List<Student> list = new ArrayList<Student>();
        String query = "SELECT STUDID, NAME, EMAIL, MOBILENO FROM STUDENTS WHERE STUDID=?";

        try (PreparedStatement pstm = conn.prepareStatement(query)) {

            pstm.setInt(1,studid);
            ResultSet rs =pstm.executeQuery();

            if (rs.next()){
                return new Student(rs.getInt("studid"),rs.getString("name"),rs.getString("email"),rs.getString("mobileno"));
            }

        }
        return null;


    }

    public void getAllStudents(){
        String query = "SELECT STUDID, NAME, EMAIL, MOBILENO FROM STUDENTS";

        try (PreparedStatement pstm = conn.prepareStatement(query)) {
            ResultSet rs =pstm.executeQuery();

            while (rs.next()){
                System.out.println(rs.getInt("studid")+" "+rs.getString("name")+" "
                        +rs.getString("mobileno")+" "+rs.getString("email"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
