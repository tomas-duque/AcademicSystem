package cesde.service;

import cesde.domain.Teacher;

import java.util.List;

public interface TeacherService {

    public Teacher createTeacherService();
    public Teacher updateTeacherService(int id);
    public Teacher getTeacherById(int id);
    public List<Teacher> getAllTeachers();
    public void deleteTeacher(int id);
}
