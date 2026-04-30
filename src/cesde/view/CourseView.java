package cesde.view;

import cesde.domain.Course;
import cesde.service.CourseServiceImpl;

import java.util.List;
import java.util.Scanner;

public class CourseView {

    private final CourseServiceImpl courseServiceImpl;

    public CourseView(CourseServiceImpl courseServiceImpl){
        this.courseServiceImpl = courseServiceImpl;
    }

    public void createCourse(){
        courseServiceImpl.createCourseService();
    }

    public void updateCourse(int id){
        courseServiceImpl.updateCourseService(id);
    }

    public List<Course> getAllCourses(){
        return courseServiceImpl.getAllCourses();
    }

    public void getCourseById(int id){
        courseServiceImpl.getCourseById(id);
    }

    public void deleteCourse(int id){
        System.out.println("Estoy en el view");
        courseServiceImpl.deleteCourse(id);
    }
}
