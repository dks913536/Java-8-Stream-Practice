package com.java.top100.set07_emp_stream_api;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Problem 64: Find the employee with the highest salary
 * in each department.
 *
 * Input: List of employees
 * Output: Highest-paid employee in each department
 */
public class P64_HighestSalaryByDepartment {
    public static void main(String[] args) {
        List<Employee> employee=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using groupingBy() and maxBy()
        // =====================================
        Map<String, Optional<Employee>> result1=employee.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(
                                Employee::getSalary
                        ))
                ));
        System.out.println(result1);
        /*
         * Explanation:
         *
         * groupingBy()
         * - Groups employees by department.
         *
         * maxBy(Comparator.comparingDouble(Employee::getSalary))
         * - Finds the employee with the maximum salary in each group.
         */

        // =====================================
        // Approach 2: Using groupingBy() and maxBy()
        // =====================================
        Map<String, Employee> result2=employee.stream()
                .collect(Collectors.groupingBy(
                            Employee::getDepartment,
                            Collectors.collectingAndThen(
                                    Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                    Optional::get)
                ));
        System.out.println(result2);
        /*
         * Explanation:
         *
         * groupingBy()
         * - Groups employees by department.
         *
         * maxBy(Comparator.comparingDouble(Employee::getSalary))
         * - Finds the employee with the maximum salary in each group.
         *
         * collectingAndThen()
         * - Applies a final transformation to each group's result.
         *
         * orElse(null)
         * - Extracts the Employee from Optional.
         *
         * Each department maps to one Employee.
         */
        // =====================================
        // Approach 3: Using toMap() + Lambda
        // =====================================
        Map<String, Employee> result3=employee.stream()
                .collect(Collectors.toMap(
                        Employee::getDepartment,
                        emp->emp,
                        (emp1, emp2)->emp1.getSalary()> emp2.getSalary() ? emp1:emp2
                ));
        System.out.println(result3);

    }
}
