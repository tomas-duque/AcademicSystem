package cesde.service;

import cesde.domain.Course;
import cesde.domain.Teacher;
import cesde.domain.School;
import cesde.repository.CourseRepository;
import cesde.util.TypeValidator;

import java.util.List;

public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    // Inyección de dependencias
    public CourseServiceImpl(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }

    @Override
    public Course createCourseService(){

        Course course = new Course();

        course.setId(TypeValidator.validateInt("Ingrese el id del curso"));
        course.setName(TypeValidator.validateString("Ingrese el nombre del curso"));
        course.setProgram(TypeValidator.validateString("Ingrese el programa"));

        // ✅ AQUÍ ESTÁ EL CAMBIO IMPORTANTE
        School school = new School();
        school.setId(TypeValidator.validateInt("Ingrese id de la escuela"));
        school.setName(TypeValidator.validateString("Ingrese nombre de la escuela"));
        school.setDirector(TypeValidator.validateString("Ingrese director de la escuela"));

        course.setSchool(school);

        // Teacher
        Teacher teacher = new Teacher();
        teacher.setName(TypeValidator.validateString("Ingrese el nombre del profesor"));
        course.setTeacher(teacher);

        course.setStartDate(TypeValidator.validateString("Ingrese fecha de inicio"));
        course.setEndDate(TypeValidator.validateString("Ingrese fecha de finalización"));

        return courseRepository.createCourseRepository(course);
    }

    @Override
    public Course updateCourseService(int id){

        Course course = courseRepository.getCourseById(id);

        if(course != null){

            System.out.println("Seleccione el dato a actualizar \n" +
                    "1. id \n" +
                    "2. Nombre \n" +
                    "3. Programa \n" +
                    "4. Escuela \n" +
                    "5. Profesor \n" +
                    "6. Fecha inicio \n" +
                    "7. Fecha fin");

            int option = TypeValidator.validateInt("Opcion: ");

            switch (option){
                case 1:
                    course.setId(TypeValidator.validateInt("Actualizar id"));
                    break;
                case 2:
                    course.setName(TypeValidator.validateString("Actualizar nombre"));
                    break;
                case 3:
                    course.setProgram(TypeValidator.validateString("Actualizar programa"));
                    break;
                case 4:
                    School school = new School();
                    school.setId(TypeValidator.validateInt("Nuevo id escuela"));
                    school.setName(TypeValidator.validateString("Nuevo nombre escuela"));
                    school.setDirector(TypeValidator.validateString("Nuevo director"));
                    course.setSchool(school);
                    break;
                case 5:
                    Teacher teacher = new Teacher();
                    teacher.setName(TypeValidator.validateString("Actualizar profesor"));
                    course.setTeacher(teacher);
                    break;
                case 6:
                    course.setStartDate(TypeValidator.validateString("Actualizar fecha inicio"));
                    break;
                case 7:
                    course.setEndDate(TypeValidator.validateString("Actualizar fecha fin"));
                    break;
                default:
                    System.out.println("Seleccione una opción válida");
            }

        } else {
            System.out.println("Curso no encontrado");
        }

        return course;
    }

    @Override
    public Course getCourseById(int id){

        Course course = courseRepository.getCourseById(id);

        if(course != null){
            System.out.println("ID: " + course.getId());
            System.out.println("Nombre: " + course.getName());
            System.out.println("Programa: " + course.getProgram());

            if(course.getSchool() != null){
                System.out.println("Escuela: " + course.getSchool().getName());
            }

            if(course.getTeacher() != null){
                System.out.println("Profesor: " + course.getTeacher().getName());
            }

        } else {
            System.out.println("Curso no encontrado");
        }

        return course;
    }

    @Override
    public List<Course> getAllCourses(){
        return courseRepository.getAllCourses();
    }

    @Override
    public void deleteCourse(int id){
        courseRepository.deleteCourseRepository(id);
    }
}

