import models.Course;
import models.Student;
import services.CourseServices;
import services.StudentServices;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class AppMenu {
    private static StudentServices studentService = new StudentServices();
    private static CourseServices courseServ = new CourseServices();
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("1.For manage student");
        System.out.println("2.For manage course ");
        System.out.println("3.For manage enrollments ");
        int n = sc.nextInt();
        sc.nextLine();

        switch (n)
        {
            case 1: {
                manageStudents(sc);
                break;
            }
            case 2: {
                manageCourses(sc);
            }
        }

    }
    public static void manageStudents(Scanner sc){

        try {
            System.out.println("\n-- Students --");
            System.out.println("1. Add student");
            System.out.println("2. Update student");
            System.out.println("3. Delete student");
            System.out.println("4. List all students");
            System.out.print("Choose: ");
            String c = sc.nextLine();

            switch (c) {
                case "1" -> {
                    System.out.println("Enter student id");
                    int studid = sc.nextInt();

                    System.out.println("Enter Stuudent Name: ");
                    String name = sc.next();

                    System.out.println("Enter mobile No: ");
                    String mobNo = sc.next();

                    System.out.println("Enter EMAIL Address: ");
                    String email = sc.next();

                    Student s = new Student(studid, name, email, mobNo);
                    studentService.addStudent(s);
                }

                case "2" ->{
                    System.out.println("Enter Student ID: ");
                    int id= sc.nextInt();
                    Student st = studentService.getStudentById(id);

                    System.out.println("What you want to update: ");
                    System.out.println("1. FOR NAME ");
                    System.out.println("2.FOR EMAIL ID ");
                    System.out.println("3.FOR MOBILE NO ");
                    int ch = sc.nextInt();

                    switch (ch){
                        case 1 -> {
                            System.out.println("Enter new name: ");
                            String name= sc.next();
                            st.setStudName(name);
                        }
                        case 2->{
                            System.out.println("Enter new Email address: ");
                            String email= sc.next();
                            st.setEmail(email);
                        }
                        case 3->{
                            System.out.println("Enter Student Mobile No: ");
                            String mobNo= sc.next();
                            st.setMobileno(mobNo);
                        }
                    }
                    studentService.updateStudent(st);
                }
                case "3"->{
                    System.out.println("Enter student Id to delete: ");
                    int sid= sc.nextInt();
                    studentService.deleteStudent(sid);
                }
                case "4"->{
                    System.out.println("The list of all students");
                    studentService.getAllStudents();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void manageCourses(Scanner sc){


        System.out.println("\n-- Courses --");
        System.out.println("1. Add Course");
        System.out.println("2. Update Course: ");
        System.out.println("3. Delete Course");
        System.out.println("4.Show all courses: ");
        int choice= sc.nextInt();

        switch (choice){
            case 1->{
                System.out.println("Enter course Id: ");
                int courseId= sc.nextInt();

                System.out.println("Enter Course name: ");
                String courseName= sc.next();

                System.out.println("Enter Duration: ");
                int dur = sc.nextInt();

                Course cs = new Course(courseId,courseName,dur);
                courseServ.addCourse(cs);
            }
            case 2->{
                System.out.println("Enter course Id to update:");
                int cid= sc.nextInt();
                System.out.println("1. For Updating name of Course:");
                System.out.println("2.For updating the duration: ");
                int ch= sc.nextInt();
                Course cor= courseServ.getCourseById(cid);
                switch (ch){
                    case 1->{
                        System.out.println("Enter new Course name ");
                        String cname= sc.next();
                        cor.setName(cname);
                    }
                    case 2->{
                        System.out.println("Enter new Duration of course: ");
                        int ndu = sc.nextInt();
                        cor.setDuration(ndu);
                    }

                }
                courseServ.updateCourse(cor);
            }
            case 3->{
                System.out.println("Enter course id for deletion -");
                int corid= sc.nextInt();
                courseServ.deleteCourse(corid);
            }
            case 4->{
                courseServ.getAllCourses();
                

            }

        }

    }
}
