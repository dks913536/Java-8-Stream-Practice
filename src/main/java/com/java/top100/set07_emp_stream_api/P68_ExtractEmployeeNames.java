package com.java.top100.set07_emp_stream_api;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Problem 68: Extract only employee names.
 *
 * Input: List of employees
 * Output: List of employee names
 */
public class P68_ExtractEmployeeNames {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using map()
        // =====================================
        List<String> result1=employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println(result1);
        /*
         * Explanation:
         * stream()
         * - Creates a stream of Employee objects.
         * map(Employee::getName)
         * - Transforms each Employee into a String containing its name.
         * collect(Collectors.toList())
         * - Collects the names into a List<String>.
         * Duplicate names are preserved.
         */
        // =====================================
        // Approach 2: Using map() + Remove duplicate employee
        // =====================================
        List<String> result2=employees.stream()
                .map(Employee::getName)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(result2);

        // =====================================
        // Approach 3: Sort the names
        // =====================================
        List<String> result3=employees.stream()
                .map(Employee::getName)
                .sorted()
                .collect(Collectors.toList());
        System.out.println(result3);

    }
}
