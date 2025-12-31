package com.ucms.service;

import com.ucms.domain.*;

public class EnrollmentService {

    public Enrollment enroll(Student student, Discipline discipline) {

        // validar pré-requisitos
        for (Discipline prereq : discipline.getPrerequisites()) {
            boolean completed = student.getEnrollments().stream()
                    .anyMatch(e -> e.getStatus() == EnrollmentStatus.CONFIRMED);
            if (!completed) {
                throw new IllegalStateException("Pré-requisitos não cumpridos");
            }
        }

        Enrollment enrollment = new Enrollment(student, discipline);
        enrollment.confirm();
        student.addEnrollment(enrollment);
        return enrollment;
    }
}
