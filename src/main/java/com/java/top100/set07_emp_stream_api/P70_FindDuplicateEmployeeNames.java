package com.java.top100.set07_emp_stream_api;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Problem 70: Find duplicate employee names.
 *
 * Input: List of employees
 * Output: Names appearing more than once
 */
public class P70_FindDuplicateEmployeeNames {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using groupingBy() and counting()
        // =====================================
        Map<String, Long> nameCount=employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getName,
                        Collectors.counting()
                ));
        System.out.println(nameCount);
        // output: {Rohit=1, Rahul=2, Priya=1, Vikash=1, Neha=1, Sneha=1, Amit=1}

        List<String> result1=nameCount.entrySet()
                .stream()
                .filter(name -> name.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println(result1); // output : [Rahul]

        /*
         * Explanation:
         * groupingBy(Employee::getName)
         * - Groups employees by their names.
         * counting() - Counts how many employees have each name.
         * entrySet().stream() - Creates a stream of map entries.
         * filter(entry -> entry.getValue() > 1)
         * - Selects names that appear more than once.
         * map(Map.Entry::getKey) - Extracts the duplicate names.
         * collect() - Collects the duplicate names into a List<String>.
         */
        // =====================================
        // Approach 2: Using Set + filter() :: Best
        // =====================================
        Set<String> seen=new HashSet<>();

        Set<String> result2=employees.stream()
                .map(Employee::getName)
                .filter(name-> !seen.add(name))
                .collect(Collectors.toSet());
        System.out.println(result2);

        /*
         * Explanation:
         * HashSet          -> stores unique employee names
         * stream()         -> converts employee list into Stream
         * map()            -> converts Employee object into employee name
         * getName()        -> extracts employee name
         * seen.add(name)   -> adds name and returns true if not present
         * !seen.add(name)  -> returns true if name is already present
         * filter()         -> keeps only duplicate employee names
         * collect()        -> collects filtered names
         * toSet()          -> stores unique duplicate names
         * Result           -> contains all duplicate employee names
         */

    }
}
