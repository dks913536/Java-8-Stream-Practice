package com.java.top100.set07_emp_stream_api;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Problem 66: Find employees earning more than a given salary.
 *
 * Input: Employee list and salary threshold
 * Output: Employees earning above the threshold
 */
public class P66_EmployeesEarningAboveSalary {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();
        double salThreshold=60000;

        // =====================================
        // Approach 1: Using filter()
        // =====================================
        List<Employee> result1=employees.stream()
                .filter(emp->emp.getSalary() > salThreshold)
                .collect(Collectors.toList());
        System.out.println(result1);
        result1.forEach(System.out::println);
        /*
         * Explanation:
         * stream()
         * - Creates a stream of employees.
         *
         * filter()
         * - Retains employees whose salary exceeds the threshold.
         *
         * collect(Collectors.toList())
         * - Collects matching employees into a List.
         */
        // =====================================
        // Approach 2: Using filter() and extracting employee names
        // =====================================
        List<String> result2=employees.stream()
                .filter(employee -> employee.getSalary() > salThreshold)
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println(result2);
        /*
        Explanation:
            - filter() selects employees earning above the threshold.
            - map() converts each matching employee into their name.
            - collect() stores the names in a list.
         */

        // =====================================
        // Approach 3: Count employee instead of list
        // =====================================
        long count=employees.stream()
                .filter(employee -> employee.getSalary() > salThreshold)
                .count();
        System.out.println(count);

        // =====================================
        // Approach 4: Any employee exists which salary is above threshold salary
        // =====================================
        boolean exists=employees.stream()
                .anyMatch(employee -> employee.getSalary() > salThreshold);
        System.out.println(exists);

    }
}
