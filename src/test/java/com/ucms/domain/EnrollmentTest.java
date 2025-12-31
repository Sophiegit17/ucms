package com.ucms.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Testes unitários para a classe Enrollment.
 *
 * Objetivo:
 * - Validar o estado inicial e as transições de estado da inscrição.
 */
class EnrollmentTest {

    /**
     * Verifica se uma inscrição começa no estado PENDING.
     */
    @Test
    void shouldStartWithPendingStatus() {
        Enrollment enrollment = new Enrollment(
                new Student(1, "Ana"),
                new Discipline("ES", "Engenharia de Software", 6)
        );

        assertEquals(EnrollmentStatus.PENDING, enrollment.getStatus());
    }

    /**
     * Verifica se o estado muda para CONFIRMED após confirmação.
     */
    @Test
    void confirmShouldSetStatusConfirmed() {
        Enrollment enrollment = new Enrollment(
                new Student(1, "Ana"),
                new Discipline("ES", "Engenharia de Software", 6)
        );

        enrollment.confirm();

        assertEquals(EnrollmentStatus.CONFIRMED, enrollment.getStatus());
    }

    /**
     * Verifica se múltiplas confirmações não alteram o estado final.
     */
    @Test
    void shouldRemainConfirmedAfterMultipleConfirmCalls() {
        Enrollment enrollment = new Enrollment(
                new Student(1, "Ana"),
                new Discipline("ES", "Engenharia de Software", 6)
        );

        enrollment.confirm();
        enrollment.confirm();

        assertEquals(EnrollmentStatus.CONFIRMED, enrollment.getStatus());
    }
}
