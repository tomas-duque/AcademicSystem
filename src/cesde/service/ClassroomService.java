package cesde.service;

import cesde.domain.Classroom;

import java.util.List;

public interface ClassroomService {

    public Classroom createClassroomService();
    public Classroom updateClassroomService(int id);
    public Classroom getClassroomById(int id);
    public List<Classroom> getAllClassrooms();
    public void deleteClassroom(int id);
}
