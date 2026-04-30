package cesde.service;

import cesde.domain.Student;
import cesde.domain.enums.Status;
import cesde.repository.StudentRepository;
import cesde.util.TypeValidator;

import java.util.List;
import java.util.Optional;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository){

        this.studentRepository = studentRepository;// Esto es una inyeccion de dependencias
    }

    @Override
    public Student createStudentService(){

        Student student = new Student();

        student.setId(TypeValidator.validateInt("Ingrese el id del estudiante"));
        student.setName(TypeValidator.validateString("Ingrese el Nombre del Estudiante"));
        student.setLastName(TypeValidator.validateString("Ingrese el apellido del estudiante"));
        student.setEmail(TypeValidator.validateString("Ingrese un email valido"));
        String statusInput = TypeValidator.validateString("Estado (ACTIVE / INACTIVE)");
        student.setStatus(Status.valueOf(statusInput.toUpperCase()));

        return studentRepository.createStudentRepository(student);
    }

    @Override
    public Student updateStudentService(int id){

        Student student = studentRepository.getStudentById(id);

        if(student != null){
            System.out.println("Seleccione el dato a actualizar \n" +
                    "1. id \n" +
                    "2. Nombre \n" +
                    "3. Apellido \n" +
                    "4. Email \n" +
                    "5. Estado ");

            int option = TypeValidator.validateInt("Opcion: ");

            switch (option){
                case 1:
                    student.setId(TypeValidator.validateInt("Actualizar id"));
                    break;
                case 2:
                    student.setName(TypeValidator.validateString("Actualizar Nombre"));
                    break;
                case 3:
                    student.setLastName(TypeValidator.validateString("Actualizar Apellido"));
                    break;
                case 4:
                    student.setEmail(TypeValidator.validateString("Actualizar Email"));
                    break;
                case 5:
                    String statusInput = TypeValidator.validateString("Nuevo estado (ACTIVE / INACTIVE)");
                    student.setStatus(Status.valueOf(statusInput.toUpperCase()));
                    break;
                default:
                    System.out.println("Seleccione una opción valida");
            }

        } else {
            System.out.println("Estudiante no encontrado");
        }

        return student;
    }

    @Override
    public Optional<Student> getStudentById(int id) {

        Student student = studentRepository.getStudentById(id);

        if(student != null) {
            System.out.println("id: " + student.getId() + "\n" +
                    "Nombre:" + student.getName() + "\n" +
                    "Apellido " + student.getLastName() + "\n" +
                    "email: " + student.getEmail() + "\n" +
                    "Status: " + student.getStatus());
        } else {
            System.out.println("Id no encontrado");
        }

        return Optional.ofNullable(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.getAllStudents();
    }

    @Override
    public void deleteStudent(int id) {
        System.out.println("Estoy en el service");
        studentRepository.deleteStudentRepository(id);
    }
}
