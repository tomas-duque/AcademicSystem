package cesde.repository;

import cesde.domain.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    List<Student> students = new ArrayList<>();

    public Student createStudentRepository(Student student){

        students.add(student);

        for (Student student1: students) {
            System.out.println(student1.getId() + " " + student1.getName() + " " + student1.getLastName());
        }


        return student;

    }


    public Student getStudentById(int id){

        for (Student student: students) {
            if(student.getId() == id){

                return student;
            }
        }

        return null;
    }

    public List<Student> getAllStudents(){

        for(Student student: students){
            System.out.println(student.getId() + " " + student.getName() + " " + student.getLastName());
        }
        return students;
    }

    public Student updateStudentRepository(int id){

        for (Student student: students) {
            if(student.getId() == id){
                return student;
            }
        }

        return null;
    }

    public void deleteStudentRepository(int id){

        boolean removed = students.removeIf(s -> s.getId() == id);

        if(removed){
            System.out.println("Estudiante eliminado");
        } else {
            System.out.println("Estudiante no encontrado");
        }
    }
}
