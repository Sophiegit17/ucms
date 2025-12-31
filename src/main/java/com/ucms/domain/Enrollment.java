package com.ucms.domain;

public class Enrollment {

    private Student student;
    private Discipline discipline;
    private EnrollmentStatus status;

    public Enrollment(Student student, Discipline discipline) {
        this.student = student;
        this.discipline = discipline;
        this.status = EnrollmentStatus.PENDING;
    }

    public void confirm() {
        status = EnrollmentStatus.CONFIRMED;
    }

    // Getters
    public Student getStudent() {
        return student;
    }
    
    public Discipline getDiscipline() {
        return discipline;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }
}
