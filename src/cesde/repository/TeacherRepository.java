package cesde.repository;

import cesde.domain.Teacher;
import java.util.ArrayList;
import java.util.List;

public class TeacherRepository {

    List<Teacher> teachers = new ArrayList<>();

    public Teacher createTeacherRepository(Teacher teacher){

        teachers.add(teacher);

        for (Teacher t : teachers) {
            System.out.println(
                    t.getId() + " " +
                            t.getName() + " " +
                            t.getLastName()
            );
        }

        return teacher;
    }

    public Teacher getTeacherById(int id){

        for (Teacher t : teachers) {
            if(t.getId() == id){
                return t;
            }
        }

        return null;
    }

    public List<Teacher> getAllTeachers(){

        for (Teacher t : teachers){
            System.out.println(
                    t.getId() + " " +
                            t.getName() + " " +
                            t.getLastName()
            );
        }

        return teachers;
    }

    public Teacher updateTeacherRepository(int id){

        for (Teacher t : teachers) {
            if(t.getId() == id){
                return t;
            }
        }

        return null;
    }

    public void deleteTeacherRepository(int id){

        boolean removed = teachers.removeIf(t -> t.getId() == id);

        if(removed){
            System.out.println("Profesor eliminado");
        } else {
            System.out.println("Profesor no encontrado");
        }
    }
}

