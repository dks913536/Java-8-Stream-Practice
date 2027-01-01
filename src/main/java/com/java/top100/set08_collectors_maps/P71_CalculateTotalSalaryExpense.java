package com.java.top100.set08_collectors_maps;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Problem 71: Calculate total salary expense.
 *
 * Input: List of employees
 * Output: Total salary expense
 */
public class P71_CalculateTotalSalaryExpense {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using mapToDouble() and sum()
        // =====================================
        double totalSal=employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();
        System.out.println(totalSal);
        /*
         * Explanation:
         * mapToDouble(Employee::getSalary)
         * - Extracts salary from each Employee.
         * - Converts Stream<Employee> into DoubleStream.
         * sum() - Calculates the total salary.
         */

        // =====================================
        // Approach 2: Using Collectors.summingDouble()
        // =====================================
        double total=employees.stream()
                .collect(Collectors.summingDouble(Employee::getSalary));
        System.out.println(total);

        //summingDouble() extracts and adds all employee salaries.

        // =====================================
        // Approach 3: Using reduce()
        // =====================================
        double total2=employees.stream()
                .map(Employee::getSalary)
                .reduce(0.0,Double::sum);
        System.out.println(total2);
        /*
         * Explanation:
         * stream()         -> converts employee list into Stream
         * map()            -> converts Employee objects into salary values
         * getSalary()      -> extracts salary from each employee
         * reduce()         -> combines all salary values into one result
         * 0.0              -> initial value of total salary
         * Double::sum      -> adds current and next salary
         * Result           -> calculates total salary of all employees
         */
    }
}
