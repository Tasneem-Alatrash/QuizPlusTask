import java.util.*;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Map<PositionEnum , Function<Employee,Double>> calculators = new HashMap<>();
        calculators.put(PositionEnum.QA ,Main::calculateQA);
        calculators.put(PositionEnum.BE , Main::calculateBE);
        calculators.put(PositionEnum.HR , Main::calculateHR);
        calculators.put(PositionEnum.FE , Main::calculateFE);

        Employee e1 = new Employee("Tasneem", PositionEnum.BE, 5000);
        Employee e2 = new Employee("Maher", PositionEnum.QA, 7000);
        Employee e3 = new Employee("Zaki", PositionEnum.HR, 6000);
        Employee e4 = new Employee("Soma", PositionEnum.FE, 4000);

        double salary1  = calculators.get(e1.getPosition()).apply(e1);
        double salary2  = calculators.get(e2.getPosition()).apply(e2);
        double salary3  = calculators.get(e3.getPosition()).apply(e3);
        double salary4  = calculators.get(e4.getPosition()).apply(e4);

        System.out.println(salary1);
        System.out.println(salary2);
        System.out.println(salary3);
        System.out.println(salary4);
    }
    static double calculateQA(Employee e) { return e.getBaseSalary() * 1.1; }
    static double calculateBE(Employee e) { return e.getBaseSalary() * 1.5; }
    static double calculateFE(Employee e) { return e.getBaseSalary() * 1.3; }
    static double calculateHR(Employee e) { return e.getBaseSalary() * 1.2; }
    enum PositionEnum { QA, BE, FE, HR }

    static class Employee {
        private String firstName;
        private PositionEnum position;
        private double baseSalary;

        public Employee(String firstName, PositionEnum position, double baseSalary) {
            this.firstName = firstName;
            this.position = position;
            this.baseSalary = baseSalary;
        }
        public String getFirstName() { return firstName; }
        public PositionEnum getPosition() { return position; }
        public double getBaseSalary() { return baseSalary; }
    }
}