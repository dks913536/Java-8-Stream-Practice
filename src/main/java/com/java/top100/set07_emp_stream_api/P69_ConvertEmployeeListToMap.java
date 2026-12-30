package com.java.top100.set07_emp_stream_api;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Problem 69: Convert an employee list to a Map.
 *
 * Input: List of employees
 * Output: Map with employee ID as key and Employee as value
 */
public class P69_ConvertEmployeeListToMap {
    public static void main(String[] args) {
        List<Employee> employees = EmployeeData.getEmployees();

        // =====================================
        // Approach 1: Using toMap()  {map[id,Employee]}
        // =====================================
        Map<Integer,Employee> result1=employees.stream()
                .collect(Collectors.toMap(Employee::getId,emp->emp));
        System.out.println(result1);
        /*
         * Explanation:
         *
         * Employee::getId
         * - Uses employee ID as the map key.
         *
         * employee -> employee or Function.identity()
         * - Uses the entire Employee object as the map value.
         *
         * Collectors.toMap()
         * - Converts the stream into a Map<Integer, Employee>.
         *
         * Employee IDs must be unique for this version.
         */

        // =====================================
        // Approach 2: Using toMap()+ handle duplicate key  {map[id,Employee]}
        // =====================================
        Map<Integer,Employee> result2=employees.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        emp->emp,
                        (existingValue,incomingValue)->existingValue));
        System.out.println(result2);
        /*
         * Explanation:
         *
         * stream()       -> converts employee list into Stream
         * collect()      -> collects stream elements into Map
         * toMap()        -> converts elements into key-value pairs
         * getId()        -> employee ID becomes Map key
         * emp -> emp     -> complete Employee object becomes Map value
         * existingValue  -> previously stored Employee (duplicate key)
         * incomingValue  -> new Employee with same key
         * merge function -> handles duplicate keys
         * existingValue  -> keeps first Employee, ignores duplicate
         */

        // =====================================
        // Approach 3: Using toMap()  - {id, name}
        // =====================================
        Map<Integer,String> result3=employees.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        Employee::getName
                ));
        System.out.println(result3);
        /*
         * Explanation:
         *
         * Employee::getId
         * - Uses employee ID as the map key.
         *
         * Employee::getName
         * - Uses employee name as the map value.
         *
         * Collectors.toMap()
         * - Converts the stream into a Map<Integer, String>.
         *
         * Employee IDs must be unique.
         * - Duplicate IDs throw IllegalStateException because
         *   no merge function is provided.
         */

        // =====================================
        // Approach 4: {map[department,List<Employee>]}
        // =====================================
        Map<String,List<Employee>> result4=employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(result4);
        /*
         * Explanation:
         *
         * Employee::getDepartment
         * - Uses employee department as the map key.
         *
         * Collectors.groupingBy()
         * - Groups employees having the same department.
         *
         * List<Employee>
         * - Stores all employees belonging to each department.
         *
         * Collectors.groupingBy()
         * - Converts the stream into a Map<String, List<Employee>>.
         *
         * Duplicate departments are automatically grouped.
         * - No merge function is required.
         */

        // =====================================
        // Approach 5: Using toMap() + Merge Function
        // {department, total salary}
        // =====================================
        Map<String,Double> result5=employees.stream()
                .collect(Collectors.toMap(Employee::getDepartment,
                        Employee::getSalary,
                        Double::sum));
        System.out.println(result5);
        /*
         * Explanation:
         *
         * Employee::getDepartment
         * - Uses employee department as the map key.
         *
         * Employee::getSalary
         * - Uses employee salary as the map value.
         *
         * Double::sum
         * - Adds existing salary and incoming salary
         *   when duplicate department keys are found.
         *
         * Collectors.toMap()
         * - Converts the stream into a Map<String, Double>.
         *
         * Duplicate departments are handled using the merge function.
         * - Result contains the total salary of each department.
         */

        // =====================================
        // Approach 6: Using toMap() + LinkedHashMap
        // {id, Employee} - Preserves Insertion Order
        // =====================================
        Map<Integer, Employee> result6=employees.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        Function.identity(),
                        (existingValue,incomingValue)->existingValue,
                        LinkedHashMap::new
                ));
        System.out.println(result6);
        /*
         * Explanation:
         *
         * Employee::getId
         * - Uses employee ID as the map key.
         *
         * Function.identity() or employee -> employee
         * - Uses the entire Employee object as the map value.
         *
         * existingValue
         * - Employee already present for the given key.
         *
         * incomingValue
         * - New employee having the same key.
         *
         * (existingValue, incomingValue) -> existingValue
         * - Keeps the existing employee when duplicate IDs are found.
         *
         * LinkedHashMap::new
         * - Creates a LinkedHashMap instead of the default HashMap.
         * - Preserves the insertion order of employee IDs.
         *
         * Collectors.toMap()
         * - Converts the stream into a Map<Integer, Employee>.
         *
         * Duplicate IDs are allowed as input.
         * - The first encountered employee is retained.
         */


    }
}
