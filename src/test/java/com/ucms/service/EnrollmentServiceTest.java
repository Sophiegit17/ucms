package com.ucms.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.ucms.domain.Discipline;
import com.ucms.domain.Enrollment;
import com.ucms.domain.EnrollmentStatus;
import com.ucms.domain.Student;

class EnrollmentServiceTest {

    /**
     * Verifica se um aluno consegue inscrever-se numa disciplina
     * que não possui pré-requisitos, sem lançar exceções.
     */
    @Test
    void shouldEnrollStudentWithoutPrerequisites() {
        Student student = new Student(1, "Ana");
        Discipline discipline = new Discipline("PA", "Programação Avançada", 6);

        EnrollmentService service = new EnrollmentService();
        assertDoesNotThrow(() -> service.enroll(student, discipline));
    }

    /**
     * Verifica se a inscrição falha quando os pré-requisitos
     * da disciplina não são cumpridos pelo aluno.
     */
    @Test
    void shouldFailWhenPrerequisitesAreNotMet() { 
        Student student = new Student(1, "Ana");

        Discipline prerequisite = new Discipline("BD", "Bases de Dados", 6);
        Discipline discipline = new Discipline("PA", "Programação Avançada", 6);
        discipline.addPrerequisite(prerequisite);

        EnrollmentService service = new EnrollmentService();

        assertThrows(IllegalStateException.class, () ->
                service.enroll(student, discipline)
        );
    }

    /**
     * Verifica se o estado da inscrição é definido como CONFIRMED
     * após uma inscrição bem-sucedida.
     */
    @Test
    void shouldConfirmEnrollmentAfterSuccessfulRegistration() { 
        Student student = new Student(2, "João");
        Discipline discipline = new Discipline("ES", "Engenharia de Software", 6);

        EnrollmentService service = new EnrollmentService();
        Enrollment enrollment = service.enroll(student, discipline);

        assertEquals(EnrollmentStatus.CONFIRMED, enrollment.getStatus());
    }

    /**
     * Verifica se a inscrição é adicionada à lista de inscrições do aluno.
     */
    @Test
    void shouldAddEnrollmentToStudent() {
         Student student = new Student(3, "Maria");
        Discipline discipline = new Discipline("POO", "Programação Orientada a Objetos", 6);

        EnrollmentService service = new EnrollmentService();
        service.enroll(student, discipline);

        assertEquals(1, student.getEnrollments().size());
    }
}
