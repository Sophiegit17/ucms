package com.ucms.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Testes unitários para a classe Grade.
 *
 * Objetivo:
 * - Validar o armazenamento e acesso ao valor da nota e ao peso.
 */
class GradeTest {

    /**
     * Verifica se o valor e o peso são corretamente armazenados e acessíveis.
     */
    @Test
    void shouldExposeValueAndWeight() {
        Grade grade = new Grade(15.5, 2.0);

        assertEquals(15.5, grade.getValue(), 0.0001);
        assertEquals(2.0, grade.getWeight(), 0.0001);
    }

    /**
     * Verifica se é permitido criar uma grade com peso zero.
     */
    @Test
    void shouldAllowZeroWeight() {
        Grade grade = new Grade(10.0, 0.0);

        assertEquals(0.0, grade.getWeight(), 0.0001);
    }
}
