package com.ucms.strategy;

import java.util.List;

import com.ucms.domain.Grade;

public interface GradeCalculationStrategy {
    double calculate(List<Grade> grades);
}
