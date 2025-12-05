package models;

public class Course {
    private int courseId;
    private String name;
    private int duration;

    public Course() {
    }

    public Course(int courseId, String name, int duration) {
        this.courseId = courseId;
        this.name = name;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
