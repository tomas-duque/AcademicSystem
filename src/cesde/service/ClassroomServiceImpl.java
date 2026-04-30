package cesde.service;

import cesde.domain.Classroom;
import cesde.domain.enums.Status;
import cesde.repository.ClassroomRepository;
import cesde.util.TypeValidator;

import java.util.List;

public class ClassroomServiceImpl implements ClassroomService {

    private final ClassroomRepository classroomRepository;

    public ClassroomServiceImpl(ClassroomRepository classroomRepository){
        this.classroomRepository = classroomRepository;
    }

    @Override
    public Classroom createClassroomService(){

        Classroom classroom = new Classroom();

        classroom.setId(TypeValidator.validateInt("Ingrese el id del salón"));
        classroom.setClassroomNumber(TypeValidator.validateString("Ingrese el número del salón"));
        classroom.setFloor(TypeValidator.validateInt("Ingrese el piso"));
        String statusInput = TypeValidator.validateString("Estado (ACTIVE / INACTIVE)");
        classroom.setStatus(Status.valueOf(statusInput.toUpperCase()));
        classroom.setCapacity(TypeValidator.validateInt("Capacidad del salón"));

        return classroomRepository.createClassroomRepository(classroom);
    }

    @Override
    public Classroom updateClassroomService(int id){

        Classroom classroom = classroomRepository.getClassroomById(id);

        if(classroom != null){

            System.out.println("Seleccione el dato a actualizar \n" +
                    "1. Id \n" +
                    "2. Número \n" +
                    "3. Piso \n" +
                    "4. Estado \n" +
                    "5. Capacidad");

            int option = TypeValidator.validateInt("Opcion: ");

            switch (option){
                case 1:
                    classroom.setId(TypeValidator.validateInt("Nuevo id"));
                    break;
                case 2:
                    classroom.setClassroomNumber(TypeValidator.validateString("Nuevo número"));
                    break;
                case 3:
                    classroom.setFloor(TypeValidator.validateInt("Nuevo piso"));
                    break;
                case 4:
                    String statusInput = TypeValidator.validateString("Nuevo estado (ACTIVE / INACTIVE)");
                    classroom.setStatus(Status.valueOf(statusInput.toUpperCase()));
                    break;
                case 5:
                    classroom.setCapacity(TypeValidator.validateInt("Nueva capacidad"));
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } else {
            System.out.println("Salón no encontrado");
        }

        return classroom;
    }

    @Override
    public Classroom getClassroomById(int id){

        Classroom classroom = classroomRepository.getClassroomById(id);

        if(classroom != null){
            System.out.println(
                    "Id: " + classroom.getId() + "\n" +
                            "Número: " + classroom.getClassroomNumber() + "\n" +
                            "Piso: " + classroom.getFloor() + "\n" +
                            "Estado: " + classroom.getStatus()+ "\n" +
                            "Capacidad: " + classroom.getCapacity()
            );
        } else {
            System.out.println("Salón no encontrado");
        }

        return classroom;
    }

    @Override
    public List<Classroom> getAllClassrooms(){
        return classroomRepository.getAllClassrooms();
    }

    @Override
    public void deleteClassroom(int id){
        classroomRepository.deleteClassroomRepository(id);
    }
}
