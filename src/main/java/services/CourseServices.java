package services;

import dao.CourseDAO;
import models.Course;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CourseServices {

    CourseDAO cd= new CourseDAO();
    public void addCourse(Course c){
        if(c.getCourseId()==0 || c.getName()== null || c.getName().isEmpty())
            throw new IllegalArgumentException("Invalid course details!!");
        else
            cd.addCourse(c);
    }

    public void updateCourse(Course c){

        cd.updateCourse(c);

    }

    public void deleteCourse(int course_id){

        cd.deleteCourse(course_id);

    }

    public Course getCourseById(int course_id){

        return cd.getCourseById(course_id);

    }

    public void getAllCourses(){

        cd.getAllCourses();

    }
}
