package cesde.userinterface;

import cesde.util.TypeValidator;
import cesde.view.*;

import java.util.Scanner;

public class MenuApp {

    Scanner sc = new Scanner(System.in);

    private final StudentView studentView;
    private final CourseView courseView;
    private final TeacherView teacherView;
    private final SchoolView schoolView;
    private final ClassroomView classroomView;

    public MenuApp(StudentView studentView,
                   CourseView courseView,
                   TeacherView teacherView,
                   SchoolView schoolView,
                   ClassroomView classroomView){

        this.studentView = studentView;
        this.courseView = courseView;
        this.teacherView = teacherView;
        this.schoolView = schoolView;
        this.classroomView = classroomView;
    }

    public void mainMenu() {

        System.out.println("Presione 1 para iniciar la Aplicación");

        int init = sc.nextInt();
        sc.nextLine();

        while (init != 0) {

            System.out.println("Seleccione una opción 1. Registro 2. Inicio de Sesion 3. Salir ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    System.out.println("Crear usuario");
                    studentView.createStudent();
                    break;

                case 2:
                    System.out.println("Iniciar Sesión");
                    boolean token = true;
                    menuApplication(token);
                    break;

                case 3:
                    System.out.println("Salir del sistema ");
                    init = 0;
                    break;

                default:
                    System.out.println("Ingrese una opción valida");
            }
        }
    }

    public void menuApplication(boolean token) {

        while (token) {
            System.out.println("Seleccione 1. Estudiante 2. Cursos 3. Profesores 4. Escuelas 5. Salones 6. Volver");

            int menu = sc.nextInt();
            sc.nextLine();
            switch (menu) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    courseMenu();
                    break;
                case 3:
                    teacherMenu();
                    break;
                case 4:
                    schoolMenu();
                    break;
                case 5:
                    classroomMenu();
                    break;
                case 6:
                    token = false;
                    break;
                default:
                    System.out.println("Seleccione una opción valida");
            }
        }
    }

    public void courseMenu() {

        boolean init = true;

        while (init) {

            System.out.println("1. Crear Curso 2. Actualizar 3. Ver Todos 4. Ver por Id 5. Eliminar 6. Volver");
            int opt = sc.nextInt();
            sc.nextLine();
            switch (opt) {
                case 1:
                    courseView.createCourse();
                    break;

                case 2:
                    courseView.updateCourse(TypeValidator.validateInt("Ingrese el id"));
                    break;

                case 3:
                    courseView.getAllCourses();
                    break;

                case 4:
                    int id = sc.nextInt();
                    sc.nextLine();
                    courseView.getCourseById(id);
                    break;

                case 5:
                    int idDelete = sc.nextInt();
                    sc.nextLine();
                    courseView.deleteCourse(idDelete);
                    break;

                case 6:
                    init = false;
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    public void studentMenu() {
        boolean init = true;
        while (init) {

            System.out.println("1. Crear 2. Actualizar 3. Ver Todos 4. Ver por Id 5. Eliminar 6. Volver");
            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1:
                    studentView.createStudent();
                    break;
                case 2:
                    studentView.updateStudent(TypeValidator.validateInt("Ingrese el id"));
                    break;
                case 3:
                    studentView.getAllStudents();
                    break;
                case 4:
                    int id = sc.nextInt();
                    sc.nextLine();
                    studentView.getStudentById(id);
                    break;
                case 5:
                    int idDelete = sc.nextInt();
                    sc.nextLine();
                    studentView.deleteStudent(idDelete);
                    break;
                case 6:
                    init = false;
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    public void teacherMenu(){

        boolean init = true;

        while(init){

            System.out.println("1. Crear 2. Actualizar 3. Ver Todos 4. Ver por Id 5. Eliminar 6. Volver");

            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt){
                case 1:
                    teacherView.createTeacher();
                    break;
                case 2:
                    teacherView.updateTeacher(TypeValidator.validateInt("Ingrese id"));
                    break;
                case 3:
                    teacherView.getAllTeachers();
                    break;
                case 4:
                    int id = sc.nextInt();
                    sc.nextLine();
                    teacherView.getTeacherById(id);
                    break;
                case 5:
                    int idDelete = sc.nextInt();
                    sc.nextLine();
                    teacherView.deleteTeacher(idDelete);
                    break;
                case 6:
                    init = false;
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    public void schoolMenu(){

        boolean init = true;
        while(init){

            System.out.println("1. Crear 2. Actualizar 3. Ver Todos 4. Ver por Id 5. Eliminar 6. Volver");

            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt){
                case 1:
                    schoolView.createSchool();
                    break;
                case 2:
                    schoolView.updateSchool(TypeValidator.validateInt("Ingrese id"));
                    break;
                case 3:
                    schoolView.getAllSchools();
                    break;
                case 4:
                    int id = sc.nextInt();
                    sc.nextLine();
                    schoolView.getSchoolById(id);
                    break;
                case 5:
                    int idDelete = sc.nextInt();
                    sc.nextLine();
                    schoolView.deleteSchool(idDelete);
                    break;
                case 6:
                    init = false;
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    public void classroomMenu(){

        boolean init = true;

        while(init){

            System.out.println("1. Crear 2. Actualizar 3. Ver Todos 4. Ver por Id 5. Eliminar 6. Volver");

            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt){
                case 1:
                    classroomView.createClassroom();
                    break;
                case 2:
                    classroomView.updateClassroom(TypeValidator.validateInt("Ingrese id"));
                    break;
                case 3:
                    classroomView.getAllClassrooms();
                    break;
                case 4:
                    int id = sc.nextInt();
                    sc.nextLine();
                    classroomView.getClassroomById(id);
                    break;
                case 5:
                    int idDelete = sc.nextInt();
                    sc.nextLine();
                    classroomView.deleteClassroom(idDelete);
                    break;
                case 6:
                    init = false;
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }
}
