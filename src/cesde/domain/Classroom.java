package cesde.domain;

import cesde.domain.enums.Status;

public class Classroom {

    private int id;
    private String classroomNumber;
    private int floor;
    private Status status;
    private int capacity;

    public Classroom(){}

    public Classroom(int id, String classroomNumber, int floor, Status status, int capacity) {
        this.id = id;
        this.classroomNumber = classroomNumber;
        this.floor = floor;
        this.status = status;
        this.capacity = capacity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClassroomNumber() {
        return classroomNumber;
    }

    public void setClassroomNumber(String classroomNumber) {
        this.classroomNumber = classroomNumber;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
