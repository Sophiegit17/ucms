package com.ucms.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Testes unitários para a classe Discipline.
 *
 * Objetivo:
 * - Validar a gestão de pré-requisitos das disciplinas.
 * - Garantir estados iniciais corretos.
 */
class DisciplineTest {

    /**
     * Verifica se uma disciplina recém-criada não possui pré-requisitos.
     */
    @Test
    void prerequisitesShouldStartEmpty() {
        Discipline discipline = new Discipline("ES", "Engenharia de Software", 6);
        assertTrue(discipline.getPrerequisites().isEmpty());
    }

    /**
     * Verifica se um pré-requisito é corretamente adicionado.
     */
    @Test
    void shouldAddPrerequisite() {
        Discipline discipline = new Discipline("PA", "Programação Avançada", 6);
        Discipline prerequisite = new Discipline("BD", "Bases de Dados", 6);

        discipline.addPrerequisite(prerequisite);

        assertEquals(1, discipline.getPrerequisites().size());
        assertSame(prerequisite, discipline.getPrerequisites().get(0));
    }

    /**
     * Verifica se uma disciplina pode ter vários pré-requisitos.
     */
    @Test
    void shouldAllowMultiplePrerequisites() {
        Discipline discipline = new Discipline("PA", "Programação Avançada", 6);

        discipline.addPrerequisite(new Discipline("BD", "Bases de Dados", 6));
        discipline.addPrerequisite(new Discipline("POO", "POO", 6));

        assertEquals(2, discipline.getPrerequisites().size());
    }

    /**
     * Verifica se a lista de pré-requisitos nunca é nula.
     */
    @Test
    void prerequisitesListShouldNotBeNull() {
        Discipline discipline = new Discipline("ES", "Engenharia de Software", 6);
        assertNotNull(discipline.getPrerequisites());
    }
}
