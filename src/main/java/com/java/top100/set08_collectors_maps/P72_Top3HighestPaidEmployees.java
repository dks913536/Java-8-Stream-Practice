package com.java.top100.set08_collectors_maps;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Problem 72: Find top 3 highest-paid employees.
 *
 * Input: List of employees
 * Output: Top 3 highest-paid employees
 */
public class P72_Top3HighestPaidEmployees {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using sorted() and limit()
        // =====================================
        List<Employee> result1=employees.stream()
                .sorted(Comparator.comparingDouble(
                        Employee::getSalary)
                        .reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(result1);
//        result1.forEach(System.out::println);

        /*
         * Explanation:
         * sorted() - Sorts employees by salary in descending order.
         * reversed() - Changes ascending order to descending order.
         * limit(3) - Selects only the first three employees.
         * collect() - Collects the result into a List.
         */

        // =====================================
        // Approach 2: Using sorted() + limit()
        // =====================================
        List<Employee> result2=employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(result2);
        /*
         * Explanation:
         * stream()          -> converts employee list into Stream
         * sorted()          -> sorts employees based on salary
         * comparing()       -> compares employees using salary
         * getSalary()       -> extracts employee salary for comparison
         * reversed()        -> sorts salary in descending order
         * limit(3)          -> selects top 3 highest-paid employees
         * collect()         -> collects stream elements into List
         * toList()          -> converts Stream into List
         * Result            -> returns top 3 employees by salary
         */
    }
}
