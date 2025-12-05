package services;

import dao.StudentDAO;
import models.Student;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentServices {
    private StudentDAO sd = new StudentDAO();
    public void addStudent(Student s) throws SQLException {
        if (s.getStudName()==null || s.getStudName().isEmpty())
            throw new IllegalArgumentException("Names cannot be empty");
        else
            sd.addStudent(s);
    }

    public void updateStudent(Student s){
        if (s.getStudentId()<=0)
            throw new IllegalArgumentException("Invalid student id");
        else
            sd.updateStudent(s);

    }

    public void deleteStudent(int studid){
        sd.deleteStudent(studid);

    }

    public Student getStudentById(int studid) throws SQLException{
        return sd.getStudentById(studid);

    }

    public void getAllStudents(){
        sd.getAllStudents();
    }
}
