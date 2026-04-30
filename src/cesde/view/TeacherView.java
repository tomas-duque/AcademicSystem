package cesde.view;

import cesde.domain.Teacher;
import cesde.service.TeacherServiceImpl;

import java.util.List;
import java.util.Scanner;

public class TeacherView {

    private final TeacherServiceImpl teacherServiceImpl;

    public TeacherView(TeacherServiceImpl teacherServiceImpl){
        this.teacherServiceImpl = teacherServiceImpl;
    }

    public void createTeacher(){
        teacherServiceImpl.createTeacherService();
    }

    public void updateTeacher(int id){
        teacherServiceImpl.updateTeacherService(id);
    }

    public List<Teacher> getAllTeachers(){
        return teacherServiceImpl.getAllTeachers();
    }

    public void getTeacherById(int id){
        teacherServiceImpl.getTeacherById(id);
    }

    public void deleteTeacher(int id){
        System.out.println("Estoy en el view");
        teacherServiceImpl.deleteTeacher(id);
    }
}
