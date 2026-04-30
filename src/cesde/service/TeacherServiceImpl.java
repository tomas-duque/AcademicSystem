package cesde.service;

import cesde.domain.Teacher;
import cesde.domain.enums.Status;
import cesde.repository.TeacherRepository;
import cesde.util.TypeValidator;

import java.util.List;

public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository){
        this.teacherRepository = teacherRepository;
    }

    @Override
    public Teacher createTeacherService(){

        Teacher teacher = new Teacher();

        teacher.setId(TypeValidator.validateInt("Ingrese el id del profesor"));
        teacher.setName(TypeValidator.validateString("Ingrese el nombre del profesor"));
        teacher.setLastName(TypeValidator.validateString("Ingrese el apellido del profesor"));
        teacher.setEmail(TypeValidator.validateString("Ingrese el email del profesor"));
        teacher.setSpecialty(TypeValidator.validateString("Ingrese la especialidad"));
        String statusInput = TypeValidator.validateString("Estado (ACTIVE / INACTIVE)");
        teacher.setStatus(Status.valueOf(statusInput.toUpperCase()));

        return teacherRepository.createTeacherRepository(teacher);
    }

    @Override
    public Teacher updateTeacherService(int id){

        Teacher teacher = teacherRepository.getTeacherById(id);

        if(teacher != null){

            System.out.println("Seleccione el dato a actualizar \n" +
                    "1. Id \n" +
                    "2. Nombre \n" +
                    "3. Apellido \n" +
                    "4. Email \n" +
                    "5. Especialidad \n" +
                    "6. Estado");

            int option = TypeValidator.validateInt("Opcion: ");

            switch (option){
                case 1:
                    teacher.setId(TypeValidator.validateInt("Nuevo id"));
                    break;
                case 2:
                    teacher.setName(TypeValidator.validateString("Nuevo nombre"));
                    break;
                case 3:
                    teacher.setLastName(TypeValidator.validateString("Nuevo apellido"));
                    break;
                case 4:
                    teacher.setEmail(TypeValidator.validateString("Nuevo email"));
                    break;
                case 5:
                    teacher.setSpecialty(TypeValidator.validateString("Nueva especialidad"));
                    break;
                case 6:
                    String statusInput = TypeValidator.validateString("Nuevo estado (ACTIVE / INACTIVE)");
                    teacher.setStatus(Status.valueOf(statusInput.toUpperCase()));
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } else {
            System.out.println("Profesor no encontrado");
        }

        return teacher;
    }

    @Override
    public Teacher getTeacherById(int id){

        Teacher teacher = teacherRepository.getTeacherById(id);

        if(teacher != null){
            System.out.println(
                    "Id: " + teacher.getId() + "\n" +
                            "Nombre: " + teacher.getName() + "\n" +
                            "Apellido: " + teacher.getLastName() + "\n" +
                            "Email: " + teacher.getEmail() + "\n" +
                            "Especialidad: " + teacher.getSpecialty() + "\n" +
                            "Estado: " + teacher.getStatus());
        } else {
            System.out.println("Profesor no encontrado");
        }

        return teacher;
    }

    @Override
    public List<Teacher> getAllTeachers(){
        return teacherRepository.getAllTeachers();
    }

    @Override
    public void deleteTeacher(int id){
        teacherRepository.deleteTeacherRepository(id);
    }
}
