package cesde.repository;

import cesde.domain.Classroom;

import java.util.ArrayList;
import java.util.List;

public class ClassroomRepository {

    List<Classroom> classrooms = new ArrayList<>();

    public Classroom createClassroomRepository(Classroom classroom){

        classrooms.add(classroom);

        for (Classroom c : classrooms){
            System.out.println(
                    c.getId() + " " +
                            c.getClassroomNumber() + " " +
                            c.getFloor()
            );
        }

        return classroom;
    }

    public Classroom getClassroomById(int id){

        for (Classroom c : classrooms){
            if(c.getId() == id){
                return c;
            }
        }

        return null;
    }

    public List<Classroom> getAllClassrooms(){

        for (Classroom c : classrooms){
            System.out.println(
                    c.getId() + " " +
                            c.getClassroomNumber() + " " +
                            c.getFloor()
            );
        }

        return classrooms;
    }

    public Classroom updateClassroomRepository(int id){

        for (Classroom c : classrooms){
            if(c.getId() == id){
                return c;
            }
        }

        return null;
    }

    public void deleteClassroomRepository(int id){

        boolean removed = classrooms.removeIf(c -> c.getId() == id);

        if(removed){
            System.out.println("Salón eliminado");
        } else {
            System.out.println("Salón no encontrado");
        }
    }
}