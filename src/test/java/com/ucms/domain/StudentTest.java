package com.ucms.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Testes unitários para a classe Student.
 *
 * Objetivo:
 * - Validar a gestão de inscrições associadas a um aluno.
 * - Garantir estados iniciais corretos e comportamento consistente.
 */
class StudentTest {

    /**
     * Verifica se um aluno recém-criado não possui inscrições.
     */
    @Test
    void shouldStartWithNoEnrollments() {
        Student student = new Student(1, "Ana");
        assertTrue(student.getEnrollments().isEmpty());
    }

    /**
     * Verifica se uma inscrição é corretamente adicionada ao aluno.
     */
    @Test
    void shouldAddEnrollment() {
        Student student = new Student(1, "Ana");
        Discipline discipline = new Discipline("ES", "Engenharia de Software", 6);
        Enrollment enrollment = new Enrollment(student, discipline);

        student.addEnrollment(enrollment);

        assertEquals(1, student.getEnrollments().size());
        assertSame(enrollment, student.getEnrollments().get(0));
    }

    /**
     * Verifica se um aluno pode ter múltiplas inscrições.
     */
    @Test
    void shouldAllowMultipleEnrollments() {
        Student student = new Student(1, "Ana");

        student.addEnrollment(new Enrollment(student,
                new Discipline("ES", "Engenharia de Software", 6)));
        student.addEnrollment(new Enrollment(student,
                new Discipline("POO", "Programação Orientada a Objetos", 6)));

        assertEquals(2, student.getEnrollments().size());
    }

    /**
     * Verifica se a lista de inscrições nunca é nula.
     */
    @Test
    void enrollmentsListShouldNotBeNull() {
        Student student = new Student(1, "Ana");
        assertNotNull(student.getEnrollments());
    }
}
