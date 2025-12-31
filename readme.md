# UCMS — University Course Management System

Projeto académico desenvolvido no âmbito da unidade curricular de Engenharia de Software.  
O sistema UCMS (University Course Management System) permite gerir alunos, disciplinas, inscrições e cálculo de classificações, aplicando princípios de engenharia de software, arquitetura em camadas e padrões de projeto.

---

## 📂 Estrutura do Projeto

- `pom.xml` — Configuração do Maven e dependências
- `src/main/java` — Código de produção
  - `domain` — Entidades do domínio (Student, Discipline, Enrollment, Grade, etc.)
  - `service` — Regras de negócio (EnrollmentService)
  - `strategy` — Estratégias de cálculo de notas (Strategy Pattern)
- `src/test/java` — Testes unitários (JUnit)

---

## ⚙️ Tecnologias Utilizadas

- Java (JDK 21)
- Apache Maven
- JUnit 5
- Visual Studio Code

---

## ▶️ Como Executar o Projeto

### 1. Pré-requisitos
- Java JDK instalado (versão 17 ou superior)
- Apache Maven instalado
- Visual Studio Code (recomendado)

### 2. Abrir o Projeto
Abrir no Visual Studio Code a pasta que contém o ficheiro `pom.xml`.

---

## 🧪 Executar os Testes

### Opção 1 — Terminal (Windows)
```powershell
C:\maven\bin\mvn.cmd clean test



| Classe Testada          | Nº de Testes |
| ----------------------- | ------------ |
| EnrollmentService       | 5            |
| SimpleAverageStrategy   | 5            |
| WeightedAverageStrategy | 4            |
| GradeCalculator         | 4            |
| Student                 | 4            |
| Discipline              | 4            |
| Enrollment              | 3            |
| Grade                   | 2            |
| **TOTAL**               | **31**       |
