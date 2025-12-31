package com.ucms.domain;

public class Grade {
    private double value;
    private double weight;

    public Grade(double value, double weight) {
        this.value = value;
        this.weight = weight;
    }

    public double getValue() {
        return value;
    }

    public double getWeight() {
        return weight;
    }
}
