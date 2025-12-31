package com.ucms.strategy;

import java.util.List;

import com.ucms.domain.Grade;

public class SimpleAverageStrategy implements GradeCalculationStrategy {

    @Override
    public double calculate(List<Grade> grades) {
    if (grades == null) {
        throw new IllegalArgumentException("Grades list cannot be null");
    }

    return grades.stream()
            .mapToDouble(Grade::getValue)
            .average()
            .orElse(0.0);
    }
}
