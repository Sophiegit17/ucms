package com.ucms.strategy;

import com.ucms.domain.Grade;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para a classe SimpleAverageStrategy.
 * Garantem que o cálculo da média simples é realizado corretamente
 * em diferentes cenários.
 */
class SimpleAverageStrategyTest {

    /**
     * Verifica se a média simples é corretamente calculada
     * a partir de várias classificações.
     */
    @Test
    void shouldCalculateAverageCorrectly() {
        SimpleAverageStrategy strategy = new SimpleAverageStrategy();

        List<Grade> grades = List.of(
                new Grade(10, 1),
                new Grade(14, 1),
                new Grade(16, 1)
        );

        double result = strategy.calculate(grades);

        assertEquals(13.33, result, 0.01);
    }

    /**
     * Verifica se o cálculo retorna o mesmo valor
     * quando existe apenas uma classificação.
     */
    @Test
    void shouldReturnSameValueForSingleGrade() {
        SimpleAverageStrategy strategy = new SimpleAverageStrategy();

        List<Grade> grades = List.of(
                new Grade(15, 1)
        );

        double result = strategy.calculate(grades);

        assertEquals(15.0, result);
    }

    /**
     * Verifica se o cálculo da média devolve 0
     * quando a lista de classificações está vazia.
     */
    @Test
    void shouldReturnZeroWhenGradeListIsEmpty() {
        SimpleAverageStrategy strategy = new SimpleAverageStrategy();

        List<Grade> grades = List.of();

        double result = strategy.calculate(grades);

        assertEquals(0.0, result);
    }

    /**
     * Verifica se o cálculo da média funciona corretamente
     * com valores decimais.
     */
    @Test
    void shouldHandleDecimalValuesCorrectly() {
        SimpleAverageStrategy strategy = new SimpleAverageStrategy();

        List<Grade> grades = List.of(
                new Grade(12.5, 1),
                new Grade(17.5, 1)
        );

        double result = strategy.calculate(grades);

        assertEquals(15.0, result);
    }

    /**
     * Verifica se o método lança exceção
     * quando a lista de classificações é nula.
     */
    @Test
    void shouldThrowExceptionWhenGradeListIsNull() {
        SimpleAverageStrategy strategy = new SimpleAverageStrategy();

        assertThrows(IllegalArgumentException.class, () ->
                strategy.calculate(null)
        );
    }
}
