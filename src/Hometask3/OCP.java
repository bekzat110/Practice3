package Hometask3;

public class OCP {

    static class Employee {
        private final String name;
        private final double baseSalary;

        public Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        public String getName() { return name; }
        public double getBaseSalary() { return baseSalary; }
    }

    // Абстракция (расширяемая)
    interface SalaryRule {
        double calculate(Employee employee);
    }

    // Реализации (добавляются без изменения существующего кода)
    static class PermanentSalaryRule implements SalaryRule {
        public double calculate(Employee e) { return e.getBaseSalary() * 1.2; }
    }

    static class ContractSalaryRule implements SalaryRule {
        public double calculate(Employee e) { return e.getBaseSalary() * 1.1; }
    }

    static class InternSalaryRule implements SalaryRule {
        public double calculate(Employee e) { return e.getBaseSalary() * 0.8; }
    }

    // Пример добавления нового типа без изменения сервиса
    static class FreelancerSalaryRule implements SalaryRule {
        public double calculate(Employee e) { return e.getBaseSalary() * 1.15; }
    }

    // Сервис закрыт для изменений, открыт для расширения через SalaryRule
    static class EmployeeSalaryService {
        private final SalaryRule rule;

        public EmployeeSalaryService(SalaryRule rule) {
            this.rule = rule;
        }

        public double calculateSalary(Employee employee) {
            return rule.calculate(employee);
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Aida", 100000);

        EmployeeSalaryService permanent = new EmployeeSalaryService(new PermanentSalaryRule());
        System.out.println("Permanent salary: " + permanent.calculateSalary(emp));

        EmployeeSalaryService intern = new EmployeeSalaryService(new InternSalaryRule());
        System.out.println("Intern salary: " + intern.calculateSalary(emp));

        EmployeeSalaryService freelancer = new EmployeeSalaryService(new FreelancerSalaryRule());
        System.out.println("Freelancer salary: " + freelancer.calculateSalary(emp));
    }
}
