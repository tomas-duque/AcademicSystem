package cesde.view;

import cesde.domain.School;
import cesde.service.SchoolServiceImpl;

import java.util.List;
import java.util.Scanner;

public class SchoolView {

    private final SchoolServiceImpl schoolServiceImpl;

    public SchoolView(SchoolServiceImpl schoolServiceImpl){
        this.schoolServiceImpl = schoolServiceImpl;
    }

    public void createSchool(){
        schoolServiceImpl.createSchoolService();
    }

    public void updateSchool(int id){
        schoolServiceImpl.updateSchoolService(id);
    }

    public List<School> getAllSchools(){
        return schoolServiceImpl.getAllSchools();
    }

    public void getSchoolById(int id){
        schoolServiceImpl.getSchoolById(id);
    }

    public void deleteSchool(int id){
        System.out.println("Estoy en el view");
        schoolServiceImpl.deleteSchool(id);
    }
}
