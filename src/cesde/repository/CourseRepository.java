package cesde.repository;

import cesde.domain.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseRepository {

    List<Course> courses = new ArrayList<>();

    public Course createCourseRepository(Course course){

        courses.add(course);

        for (Course course1: courses) {
            System.out.println(course1.getId() + " " + course1.getName());
        }

        return course;
    }

    public Course getCourseById(int id){

        for (Course course: courses) {
            if(course.getId() == id){
                return course;
            }
        }

        return null;
    }

    public List<Course> getAllCourses(){

        for(Course course: courses){
            System.out.println(course.getId() + " " + course.getName());
        }

        return courses;
    }

    public Course updateCourseRepository(int id){

        for (Course course: courses) {
            if(course.getId() == id){
                return course;
            }
        }

        return null;
    }

    public void deleteCourseRepository(int id){

        boolean removed = courses.removeIf(c -> c.getId() == id);

        if(removed){
            System.out.println("Curso eliminado");
        } else {
            System.out.println("Curso no encontrado");
        }
    }
}

