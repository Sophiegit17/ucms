package com.ucms.ui;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

import com.ucms.domain.Discipline;
import com.ucms.domain.Enrollment;
import com.ucms.domain.Grade;
import com.ucms.domain.GradeCalculator;
import com.ucms.domain.Student;
import com.ucms.service.EnrollmentService;
import com.ucms.strategy.SimpleAverageStrategy;
import com.ucms.strategy.WeightedAverageStrategy;

/**
 * UI simples de consola para demonstrar funcionalidades do UCMS.
 * Permite gerir alunos, disciplinas, pré-requisitos, inscrições e cálculo de médias.
 */
public class Main {

    private final Scanner in = new Scanner(System.in);

    // “Base de dados” em memória (para demo)
    private final Map<Integer, Student> students = new HashMap<>();
    private final Map<String, Discipline> disciplines = new HashMap<>();

    private final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        seedDemoData();

        while (true) {
            printMenu();
            int op = readInt("Escolhe uma opção: ");

            switch (op) {
                case 1 -> createStudent();
                case 2 -> createDiscipline();
                case 3 -> addPrerequisite();
                case 4 -> enrollStudent();
                case 5 -> listStudents();
                case 6 -> listDisciplines();
                case 7 -> calculateFinalGrade();
                case 0 -> {
                    System.out.println("A sair...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== UCMS (UI Consola) =====");
        System.out.println("1) Criar aluno");
        System.out.println("2) Criar disciplina");
        System.out.println("3) Adicionar pré-requisito a disciplina");
        System.out.println("4) Inscrever aluno em disciplina");
        System.out.println("5) Listar alunos e inscrições");
        System.out.println("6) Listar disciplinas e pré-requisitos");
        System.out.println("7) Calcular nota final (média simples / ponderada)");
        System.out.println("0) Sair");
        System.out.println("=============================");
    }

    // ----- Funcionalidades -----

    private void createStudent() {
        int id = readInt("ID do aluno: ");
        String name = readString("Nome do aluno: ");

        if (students.containsKey(id)) {
            System.out.println("Já existe um aluno com esse ID.");
            return;
        }

        students.put(id, new Student(id, name));
        System.out.println("Aluno criado com sucesso.");
    }

    private void createDiscipline() {
        String code = readString("Código da disciplina (ex: ES): ").toUpperCase(Locale.ROOT);
        String name = readString("Nome da disciplina: ");
        int credits = readInt("Créditos: ");

        if (disciplines.containsKey(code)) {
            System.out.println("Já existe uma disciplina com esse código.");
            return;
        }

        disciplines.put(code, new Discipline(code, name, credits));
        System.out.println("Disciplina criada com sucesso.");
    }

    private void addPrerequisite() {
        String targetCode = readString("Código da disciplina alvo: ").toUpperCase(Locale.ROOT);
        String prereqCode = readString("Código do pré-requisito: ").toUpperCase(Locale.ROOT);

        Discipline target = disciplines.get(targetCode);
        Discipline prereq = disciplines.get(prereqCode);

        if (target == null || prereq == null) {
            System.out.println("Disciplina alvo ou pré-requisito não encontrado.");
            return;
        }

        target.addPrerequisite(prereq);
        System.out.println("Pré-requisito adicionado.");
    }

    private void enrollStudent() {
        int studentId = readInt("ID do aluno: ");
        String disciplineCode = readString("Código da disciplina: ").toUpperCase(Locale.ROOT);

        Student student = students.get(studentId);
        Discipline discipline = disciplines.get(disciplineCode);

        if (student == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }
        if (discipline == null) {
            System.out.println("Disciplina não encontrada.");
            return;
        }

        try {
            Enrollment enrollment = enrollmentService.enroll(student, discipline);
            System.out.println("Inscrição criada. Estado: " + enrollment.getStatus());
        } catch (IllegalStateException ex) {
            System.out.println("Falha na inscrição: " + ex.getMessage());
        }
    }

    private void listStudents() {
        if (students.isEmpty()) {
            System.out.println("Sem alunos.");
            return;
        }

        System.out.println("\n--- Alunos ---");
        for (Student s : students.values()) {
            System.out.println("Aluno #" + s.getStudentId() + " - " + s.getName());
            if (s.getEnrollments().isEmpty()) {
                System.out.println("  (sem inscrições)");
            } else {
                for (Enrollment e : s.getEnrollments()) {
                    System.out.println("  - " + e.getDiscipline().getCode() + " | " + e.getDiscipline().getName()
                            + " | Estado: " + e.getStatus());
                }
            }
        }
    }

    private void listDisciplines() {
        if (disciplines.isEmpty()) {
            System.out.println("Sem disciplinas.");
            return;
        }

        System.out.println("\n--- Disciplinas ---");
        for (Discipline d : disciplines.values()) {
            System.out.println(d.getCode() + " - " + d.getName() + " (" + d.getCredits() + " ECTS)");
            if (d.getPrerequisites().isEmpty()) {
                System.out.println("  Pré-requisitos: (nenhum)");
            } else {
                System.out.print("  Pré-requisitos: ");
                for (int i = 0; i < d.getPrerequisites().size(); i++) {
                    System.out.print(d.getPrerequisites().get(i).getCode());
                    if (i < d.getPrerequisites().size() - 1) System.out.print(", ");
                }
                System.out.println();
            }
        }
    }

    private void calculateFinalGrade() {
        System.out.println("\nEscolhe o tipo de cálculo:");
        System.out.println("1) Média simples");
        System.out.println("2) Média ponderada");
        int type = readInt("Opção: ");

        GradeCalculator calculator = switch (type) {
            case 1 -> new GradeCalculator(new SimpleAverageStrategy());
            case 2 -> new GradeCalculator(new WeightedAverageStrategy());
            default -> null;
        };

        if (calculator == null) {
            System.out.println("Opção inválida.");
            return;
        }

        int n = readInt("Quantas notas queres inserir? ");
        List<Grade> grades = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            double value = readDouble("Nota " + i + " (ex: 14.5): ");
            double weight = (type == 2) ? readDouble("Peso " + i + " (ex: 0.3 ou 2): ") : 1.0;
            grades.add(new Grade(value, weight));
        }

        double result = calculator.calculateFinalGrade(grades);
        System.out.printf(Locale.ROOT, "Nota final: %.2f%n", result);
    }

    // ----- Utilitários de leitura -----

    private int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Tenta novamente.");
            }
        }
    }

    private double readDouble(String msg) {
        while (true) {
            System.out.print(msg);
            String s = in.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Tenta novamente.");
            }
        }
    }

    private String readString(String msg) {
        System.out.print(msg);
        return in.nextLine().trim();
    }

    // Dados iniciais 
    private void seedDemoData() {
        Student s1 = new Student(1, "Ana");
        Student s2 = new Student(2, "João");
        students.put(s1.getStudentId(), s1);
        students.put(s2.getStudentId(), s2);

        Discipline bd = new Discipline("BD", "Bases de Dados", 6);
        Discipline es = new Discipline("ES", "Engenharia de Software", 6);
        Discipline pa = new Discipline("PA", "Programação Avançada", 6);

        pa.addPrerequisite(bd);

        disciplines.put(bd.getCode(), bd);
        disciplines.put(es.getCode(), es);
        disciplines.put(pa.getCode(), pa);
    }
}
