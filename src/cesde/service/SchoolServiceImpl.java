package cesde.service;

import cesde.domain.School;
import cesde.repository.SchoolRepository;
import cesde.util.TypeValidator;

import java.util.List;

public class SchoolServiceImpl implements SchoolService {

    private final SchoolRepository schoolRepository;

    public SchoolServiceImpl(SchoolRepository schoolRepository){
        this.schoolRepository = schoolRepository;
    }

    @Override
    public School createSchoolService(){

        School school = new School();

        school.setId(TypeValidator.validateInt("Ingrese el id de la escuela"));
        school.setName(TypeValidator.validateString("Ingrese el nombre de la escuela"));
        school.setDirector(TypeValidator.validateString("Ingrese el director de la escuela"));

        return schoolRepository.createSchoolRepository(school);
    }

    @Override
    public School updateSchoolService(int id){

        School school = schoolRepository.getSchoolById(id);

        if(school != null){

            System.out.println("Seleccione el dato a actualizar \n" +
                    "1. Id \n" +
                    "2. Nombre \n" +
                    "3. Director");

            int option = TypeValidator.validateInt("Opcion: ");

            switch (option){
                case 1:
                    school.setId(TypeValidator.validateInt("Nuevo id"));
                    break;
                case 2:
                    school.setName(TypeValidator.validateString("Nuevo nombre"));
                    break;
                case 3:
                    school.setDirector(TypeValidator.validateString("Nuevo director"));
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } else {
            System.out.println("Escuela no encontrada");
        }

        return school;
    }

    @Override
    public School getSchoolById(int id){

        School school = schoolRepository.getSchoolById(id);

        if(school != null){
            System.out.println(
                    "Id: " + school.getId() + "\n" +
                            "Nombre: " + school.getName() + "\n" +
                            "Director: " + school.getDirector()
            );
        } else {
            System.out.println("Escuela no encontrada");
        }

        return school;
    }

    @Override
    public List<School> getAllSchools(){
        return schoolRepository.getAllSchools();
    }

    @Override
    public void deleteSchool(int id){
        schoolRepository.deleteSchoolRepository(id);
    }
}
