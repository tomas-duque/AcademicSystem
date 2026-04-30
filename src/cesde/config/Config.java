package cesde.config;

import cesde.repository.*;
import cesde.service.*;
import cesde.view.*;
import cesde.userinterface.MenuApp;

public class Config {

    public static MenuApp createMenuApp() {

        StudentRepository studentRepository = new StudentRepository();
        StudentServiceImpl studentService = new StudentServiceImpl(studentRepository);
        StudentView studentView = new StudentView(studentService);

        CourseRepository courseRepository = new CourseRepository();
        CourseServiceImpl courseService = new CourseServiceImpl(courseRepository);
        CourseView courseView = new CourseView(courseService);

        TeacherRepository teacherRepository = new TeacherRepository();
        TeacherServiceImpl teacherService = new TeacherServiceImpl(teacherRepository);
        TeacherView teacherView = new TeacherView(teacherService);

        SchoolRepository schoolRepository = new SchoolRepository();
        SchoolServiceImpl schoolService = new SchoolServiceImpl(schoolRepository);
        SchoolView schoolView = new SchoolView(schoolService);

        ClassroomRepository classroomRepository = new ClassroomRepository();
        ClassroomServiceImpl classroomService = new ClassroomServiceImpl(classroomRepository);
        ClassroomView classroomView = new ClassroomView(classroomService);

        return new MenuApp(
                studentView,
                courseView,
                teacherView,
                schoolView,
                classroomView
        );
    }
}
