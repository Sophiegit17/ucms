package com.ucms.domain;

import java.util.ArrayList;
import java.util.List;

public class Discipline {

    private String code;
    private String name;
    private int credits;
    private List<Discipline> prerequisites = new ArrayList<>();

    public Discipline(String code, String name, int credits) {
        this.code = code;
        this.name = name;
        this.credits = credits;
    }

    public void addPrerequisite(Discipline discipline) {
        prerequisites.add(discipline);
    }

    public String getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    public int getCredits() {
        return credits;
    }
    
    public List<Discipline> getPrerequisites() {
        return prerequisites;
    }
}
