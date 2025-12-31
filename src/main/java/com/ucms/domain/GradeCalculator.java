package com.ucms.domain;

import java.util.List;

import com.ucms.strategy.GradeCalculationStrategy;

public class GradeCalculator {

    private GradeCalculationStrategy strategy;

    public GradeCalculator(GradeCalculationStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(GradeCalculationStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy cannot be null");
        }
        this.strategy = strategy;
    }

    public double calculateFinalGrade(List<Grade> grades) {
        return strategy.calculate(grades);
    }
}