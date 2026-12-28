package com.java.top100.set07_emp_stream_api;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Problem 65: Find the employee with the lowest salary
 * in each department.
 *
 * Input: List of employees
 * Output: Lowest-paid employee in each department
 */
public class P65_LowestSalaryByDepartment {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using groupingBy() and minBy()
        // =====================================
        Map<String, Optional<Employee>> result1=employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.minBy(Comparator.comparingDouble(Employee::getSalary))
                ));
        System.out.println(result1);
        /*
        * Explanation:
         *
         * groupingBy()
                * - Groups employees by department.
                *
                * minBy(Comparator.comparingDouble(Employee::getSalary))
                * - Finds the employee with the minimum salary.
         */
        // =====================================
        // Approach 2: Using groupingBy() and minBy() + Using Optional
        // =====================================
        Map<String, Employee> result2=employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.minBy(
                                Comparator.comparingDouble(Employee::getSalary)
                        ),Optional::get)
                ));
        System.out.println(result2);
        /*
         * Explanation:
         *
         * groupingBy()
         * - Groups employees by department.
         *
         * minBy(Comparator.comparingDouble(Employee::getSalary))
         * - Finds the employee with the minimum salary.
         *
         * collectingAndThen()
         * - Transforms the Optional<Employee> result.
         *
         * orElse(null)
         * - Extracts the Employee.
         */

        // =====================================
        // Approach 3: Using toMap() and a merge function
        // =====================================
        Map<String, Employee> result3=employees.stream()
                .collect(Collectors.toMap(Employee::getDepartment,
                        emp->emp,
                        (emp1,emp2)->emp1.getSalary() < emp2.getSalary()?emp1:emp2));
        System.out.println(result3);
        /*
        Explanation:
            - toMap() creates a department-to-employee map.
            - The merge function compares two employees from the same department.
            - It retains the employee with the lower salary.
         */

    }

}
