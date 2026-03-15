package employee;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeAppl {
    private static class EmployeeShort {
        String name;
        int salary;

        public EmployeeShort(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + " - " + salary + " $";
        }
    }

    public static void main(String[] args) {
        String company1 = "IBM";
        String company2 = "Google";
        String company3 = "Facebook";

        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee(1, "Mike", company1, 1000),
                new Employee(2, "John", company1, 2000),
                new Employee(3, "Peter", company1, 3000),

                new Employee(4, "David", company2, 4000),
                new Employee(5, "Hanna", company2, 5000),
                new Employee(6, "George", company2, 6000),
                new Employee(7, "Jack", company2, 7000),

                new Employee(7, "Sara", company3, 7000),
                new Employee(8, "Tom", company3, 8000),
                new Employee(9, "Emily", company3, 9000),
                new Employee(10, "Julie", company3, 10000),
                null
        ));

        displayAverageMinMaxSalary(employees);
        System.out.println();


        displayAverageSalary(employees, company2);
        System.out.println();

        displayEmployeesAvgSalary(employees);
        System.out.println();

//        System.out.println();
//        displayEmployeesAvgSalaryCycle(employees);

        System.out.println("Biggest Companies: ");
        displayBiggestCompanies(employees);
        System.out.println();

        displayAverageSalaryReduce(employees);
    }

    private static void displayAverageSalaryReduce(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }
        var listValidSalaries = employees.stream()
                .filter(Objects::nonNull)
                .map(Employee::getSalary)
                .toList();
        int sum = listValidSalaries.stream().reduce(0, (a, b) -> a + b);
        System.out.printf("Average Salary (reduce): %.2f $%n", (double) sum / listValidSalaries.size());
    }

    private static void displayAverageMinMaxSalary(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }
        IntSummaryStatistics stats = employees.stream()
                .filter(Objects::nonNull)
                .mapToInt(Employee::getSalary)
                .summaryStatistics();
        System.out.printf("Average salary: %.2f $%n", stats.getAverage());
        System.out.printf("Min salary: %d $%n", stats.getMin());
        System.out.printf("Max salary: %d $%n", stats.getMax());
    }

    private static void displayAverageSalary(List<Employee> employees, String company) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }
        double averageSalary = employees.stream()
                .filter(Objects::nonNull)
                .filter(e -> Objects.equals(company, e.getCompany()))
                .mapToInt(Employee::getSalary)
                .average()
                .orElse(0);
        System.out.printf("Average salary in %s: %.2f $%n", company, averageSalary);
    }

    private static void displayEmployeesAvgSalary(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }
        double averageSalary = employees.stream()
                .filter(Objects::nonNull)
                .mapToInt(Employee::getSalary)
                .average()
                .orElse(0);
        employees.stream()
                .filter(Objects::nonNull)
                .filter(e -> e.getSalary() > averageSalary)
                .map(e -> new EmployeeShort(e.getName(), e.getSalary()))
                .forEach(System.out::println);
    }

    private static void displayEmployeesAvgSalaryCycle(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }
        double avg = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e != null) {
                avg += e.getSalary();
                count++;
            }
        }
        if (count != 0) {
            avg /= count;
        }
        for (Employee e : employees) {
            if (e != null && e.getSalary() > avg) {
                System.out.println(e.getName() + " - " + e.getSalary() + "$");
            }
        }
    }

    private static void displayBiggestCompanies(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }
        Map<String, Integer> companiesAndEmployees = employees.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(Employee::getCompany, e -> 1, Integer::sum));
//        System.out.println(companiesAndEmployees);
        int maxEmployee = companiesAndEmployees.values().stream().max(Integer::compare).get();
        companiesAndEmployees.entrySet().stream().filter(e -> e.getValue() == maxEmployee).map(Map.Entry::getKey).forEach(System.out::println);
    }
}

