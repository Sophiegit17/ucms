package com.ucms.strategy;

import java.util.List;

import com.ucms.domain.Grade;

public class WeightedAverageStrategy implements GradeCalculationStrategy {

    @Override
    public double calculate(List<Grade> grades) {
        if (grades == null) throw new IllegalArgumentException("Grades list cannot be null");
        if (grades.isEmpty()) return 0.0;

        double weightedSum = 0.0;
        double totalWeight = 0.0;

        for (Grade g : grades) {
            weightedSum += g.getValue() * g.getWeight();
            totalWeight += g.getWeight();
        }

        if (totalWeight == 0.0) return 0.0;
        return weightedSum / totalWeight;
    }
}
