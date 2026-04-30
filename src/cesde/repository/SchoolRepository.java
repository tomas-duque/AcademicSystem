package cesde.repository;

import cesde.domain.School;

import java.util.ArrayList;
import java.util.List;

public class SchoolRepository {

    List<School> schools = new ArrayList<>();

    public School createSchoolRepository(School school){

        schools.add(school);

        for (School s : schools){
            System.out.println(
                    s.getId() + " " +
                            s.getName() + " " +
                            s.getDirector()
            );
        }

        return school;
    }

    public School getSchoolById(int id){

        for (School s : schools){
            if(s.getId() == id){
                return s;
            }
        }

        return null;
    }

    public List<School> getAllSchools(){

        for (School s : schools){
            System.out.println(
                    s.getId() + " " +
                            s.getName() + " " +
                            s.getDirector()
            );
        }

        return schools;
    }

    public School updateSchoolRepository(int id){

        for (School s : schools){
            if(s.getId() == id){
                return s;
            }
        }

        return null;
    }

    public void deleteSchoolRepository(int id){

        boolean removed = schools.removeIf(s -> s.getId() == id);

        if(removed){
            System.out.println("Escuela eliminada");
        } else {
            System.out.println("Escuela no encontrada");
        }
    }
}