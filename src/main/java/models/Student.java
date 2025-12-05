package models;

public class Student {
    private int studentId;
    private String studName;
    private String email;
    private String mobileno;
//    private Student s;

    public Student() {
    }

    public Student(int studentId, String studName, String email, String mobileno) {
        this.studentId = studentId;
        this.studName = studName;
        this.email = email;
        this.mobileno = mobileno;

    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudName() {
        return studName;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileno() {
        return mobileno;
    }

    public void setMobileno(String mobileno) {
        this.mobileno = mobileno;
    }


}
