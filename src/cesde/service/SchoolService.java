package cesde.service;

import cesde.domain.School;

import java.util.List;

public interface SchoolService {

    public School createSchoolService();
    public School updateSchoolService(int id);
    public School getSchoolById(int id);
    public List<School> getAllSchools();
    public void deleteSchool(int id);
}
