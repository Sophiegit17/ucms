package com.ucms.strategy;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.ucms.domain.Grade;

/**
 * Testes unitários para a WeightedAverageStrategy.
 * Validam o cálculo de média ponderada e casos limite.
 */
class WeightedAverageStrategyTest {

    /**
     * Verifica se a média ponderada é calculada corretamente.
     */
    @Test
    void shouldCalculateWeightedAverageCorrectly() {
        WeightedAverageStrategy strategy = new WeightedAverageStrategy();

        double result = strategy.calculate(List.of(
                new Grade(10, 1),
                new Grade(20, 3)
        ));

        assertEquals(17.5, result, 0.0001);
    }

    /**
     * Verifica se devolve 0 quando a lista é vazia.
     */
    @Test
    void shouldReturnZeroWhenListIsEmpty() {
        WeightedAverageStrategy strategy = new WeightedAverageStrategy();
        assertEquals(0.0, strategy.calculate(List.of()), 0.0001);
    }

    /**
     * Verifica se lança exceção quando a lista é nula.
     */
    @Test
    void shouldThrowExceptionWhenListIsNull() {
        WeightedAverageStrategy strategy = new WeightedAverageStrategy();
        assertThrows(IllegalArgumentException.class, () -> strategy.calculate(null));
    }

    /**
     * Verifica se devolve 0 quando o peso total é 0.
     */
    @Test
    void shouldReturnZeroWhenTotalWeightIsZero() {
        WeightedAverageStrategy strategy = new WeightedAverageStrategy();

        double result = strategy.calculate(List.of(
                new Grade(10, 0),
                new Grade(20, 0)
        ));

        assertEquals(0.0, result, 0.0001);
    }
}
