package cesde.service;

import cesde.domain.Course;
import java.util.List;

public interface CourseService {

    public Course createCourseService();
    public Course updateCourseService(int id);
    public Course getCourseById(int id);
    public List<Course> getAllCourses();
    public void deleteCourse(int id);
}

