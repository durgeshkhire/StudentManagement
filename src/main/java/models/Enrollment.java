package models;

import java.sql.Date;

public class Enrollment {
    private int enrollId;
    private int studId;
    private int courseId;
    private Date enrollDate;

    public Enrollment(int enrollId, int studId, int courseId, Date enrollDate) {
        this.enrollId = enrollId;
        this.studId = studId;
        this.courseId = courseId;
        this.enrollDate = enrollDate;
    }

    public int getEnrollId() {
        return enrollId;
    }

    public void setEnrollId(int enrollId) {
        this.enrollId = enrollId;
    }

    public int getStudId() {
        return studId;
    }

    public void setStudId(int studId) {
        this.studId = studId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public Date getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(Date enrollDate) {
        this.enrollDate = enrollDate;
    }
}
