package com.java.top100.set08_collectors_maps;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Problem 74: Partition employees by salary.
 *
 * Input: List of employees
 * Condition: Salary > 50000
 * Output: Employees partitioned into two groups
 */
public class P74_PartitionEmployeesBySalary {
    public static void main(String[] args) {
        List<Employee> employees=EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using partitioningBy()
        // =====================================
        Map<Boolean,List<Employee>> result1=employees.stream()
                .collect(Collectors.partitioningBy(emp->emp.getSalary()>50000));

        System.out.println("Salary > 50000:");
        result1.get(true).forEach(System.out::println);

        System.out.println("Salary < 50000:");
        result1.get(false).forEach(System.out::println);
        /*
         * Explanation:
         * partitioningBy() - Divides employees into two groups based on a condition.
         * true - Employees earning more than 50000.
         * false - Employees earning 50000 or less.
         * Returns Map<Boolean, List<Employee>>.
         */

        // =====================================
        // Approach 2: Count in each partition
        // =====================================
        Map<Boolean,Long> result2=employees.stream()
                .collect(Collectors.partitioningBy(
                        emp->emp.getSalary() > 50000,
                        Collectors.counting()
                ));
        System.out.println(result2);
        /*
         * Explanation:
         * stream()          -> converts employee list into Stream
         * collect()         -> collects stream elements into Map
         * partitioningBy()  -> divides employees into two groups based on condition
         * getSalary()       -> extracts employee salary
         * > 50000           -> checks whether salary is greater than 50000
         * counting()        -> counts employees in each partition
         * Map<Boolean,Long> -> stores condition result (true/false) and count
         * true              -> employees having salary greater than 50000
         * false             -> employees having salary less than or equal to 50000
         * Result            -> returns employee count in both partitions
         */

    }
}
