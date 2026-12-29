package com.java.top100.set07_emp_stream_api;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Problem 67: Find all employees from the IT department.
 *
 * Input: List of employees
 * Output: Employees belonging to IT
 */
public class P67_FindITEmployees {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();
        // =====================================
        // Approach 1: Using filter()
        // =====================================
        List<Employee> result1=employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .collect(Collectors.toList());
        System.out.println(result1);
        /*
         * Explanation:
         *
         * filter()
         * - Selects employees belonging to the IT department.
         *
         * "IT".equals(employee.getDepartment())
         * - Compares department names safely when the department
         *   field might be null.
         *
         * collect(Collectors.toList())
         * - Collects matching employees into a List.
         */
        // =====================================
        // Approach 2: Using filter() + case sensitive match
        // =====================================
        List<Employee> result2=employees.stream()
                .filter(employee -> employee.getDepartment().equalsIgnoreCase("it"))
                .collect(Collectors.toList());
        System.out.println(result2);

        // =====================================
        // Approach 3: Using filter() + dynamic department
        // =====================================
        String dept="IT";
        List<Employee> result3=employees.stream()
                .filter(employee -> dept.equals(employee.getDepartment()))
                .collect(Collectors.toList());
        System.out.println(result3);

        // =====================================
        // Approach 4: Get only names
        // =====================================
        List<String> result4=employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println(result4);

        // =====================================
        // Approach 5: Count employee in IT
        // =====================================
        long count=employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .count();
        System.out.println(count);
    }
}
