package com.java.top100.set08_collectors_maps;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Problem 73: Count employees in the IT department.
 *
 * Input: List of employees
 * Output: Number of IT employees
 */
public class P73_CountEmployeesInITDepartment {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using filter() and count()
        // =====================================
        long result1=employees.stream()
                .filter(emp-> "IT".equals(emp.getDepartment()))
                .count();
        System.out.println(result1);
        /*
         * Explanation:
         * stream()         -> converts employee list into Stream
         * filter()         -> filters employees based on condition
         * getDepartment()  -> extracts employee department
         * "IT".equals()    -> checks whether department is IT
         * count()          -> counts matching employees
         * Result           -> returns total number of IT employees
         */

        // =====================================
        // Approach 2: Using Collectors.counting()
        // =====================================
        long result2=employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .collect(Collectors.counting());
        System.out.println(result2);
        /*
         * Explanation:
         * stream()          -> converts employee list into Stream
         * filter()          -> filters employees based on condition
         * getDepartment()   -> extracts employee department
         * "IT".equals()     -> checks whether department is IT
         * collect()         -> collects stream elements using Collector
         * counting()        -> counts the filtered employees
         * Result            -> returns total number of IT employees
         */

        // =====================================
        // Approach 3: Using groupingBy() and counting()
        // =====================================
        Map<String,Long> result3=employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()
                ));
        System.out.println(result3);
        System.out.println(result3.get("IT"));

        /*
         * Explanation:
         * stream()         -> converts employee list into Stream
         * collect()        -> collects stream elements into Map
         * groupingBy()     -> groups employees based on department
         * getDepartment()  -> department becomes Map key
         * counting()       -> counts employees in each department
         * Map<String,Long> -> stores department and employee count
         * get("IT")        -> returns employee count of IT department
         * Result           -> returns employee count for every department
         */

    }
}
