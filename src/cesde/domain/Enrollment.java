package cesde.domain;

import cesde.domain.enums.Status;

public class Enrollment {

    // Atributes

    private int id;
    private String date;
    private Student student;
    private Course course;
    private Classroom classroom;
    private Status status;

    // Constructores

    public Enrollment(){}

    public Enrollment(int id, String date, Student student, Course course, Classroom classroom, Status status) {
        this.id = id;
        this.date = date;
        this.student = student;
        this.course = course;
        this.classroom = classroom;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
