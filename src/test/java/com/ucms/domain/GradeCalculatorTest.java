package com.ucms.domain;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.ucms.strategy.SimpleAverageStrategy;
import com.ucms.strategy.WeightedAverageStrategy;

/**
 * Testes unitários para GradeCalculator.
 * Verificam o uso correto das estratégias e a possibilidade de trocar a estratégia.
 */
class GradeCalculatorTest {

    /**
     * Verifica se o GradeCalculator calcula a nota final usando a estratégia configurada.
     */
    @Test
    void shouldCalculateFinalGradeUsingConfiguredStrategy() {
        GradeCalculator calculator = new GradeCalculator(new SimpleAverageStrategy());

        double result = calculator.calculateFinalGrade(List.of(
                new Grade(10, 1),
                new Grade(20, 1)
        ));

        assertEquals(15.0, result, 0.0001);
    }

    /**
     * Verifica se é possível trocar a estratégia (Strategy Pattern) sem quebrar o cálculo.
     */
    @Test
    void shouldAllowChangingStrategy() {
        GradeCalculator calculator = new GradeCalculator(new SimpleAverageStrategy());

        calculator.setStrategy(new WeightedAverageStrategy());

        double result = calculator.calculateFinalGrade(List.of(
                new Grade(10, 1),
                new Grade(20, 3)
        ));

        // (10*1 + 20*3) / (1+3) = 17.5
        assertEquals(17.5, result, 0.0001);
    }

    /**
     * Verifica se lançar exceção ao tentar criar o GradeCalculator com estratégia nula.
     */
    @Test
    void shouldThrowExceptionWhenStrategyIsNullInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new GradeCalculator(null));
    }

    /**
     * Verifica se lançar exceção ao tentar definir estratégia nula.
     */
    @Test
    void shouldThrowExceptionWhenSettingNullStrategy() {
        GradeCalculator calculator = new GradeCalculator(new SimpleAverageStrategy());
        assertThrows(IllegalArgumentException.class, () -> calculator.setStrategy(null));
    }
}
