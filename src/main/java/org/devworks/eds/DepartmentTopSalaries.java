package org.devworks.eds;

import java.util.*;
import java.util.stream.Collectors;

//find the top n salaries from each department
//first group by department then find the top in each department
public class DepartmentTopSalaries {
    public static void main(String[] args) {
        List<Employee> employees =
                Arrays.asList(
                        new Employee("Alice", "F", 21, "IT", 90000),
                        new Employee("Bob", "F", 23, "IT", 105000),
                        new Employee("Charlie", "M", 45, "HR", 60000),
                        new Employee("Daisy", "F", 65, "HR", 75000));

        Map<String, List<Employee>> collect = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(Collectors.toList(), list -> list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(2).toList())));

        collect.entrySet().forEach(entry -> System.out.println("Department: "+"Top Salary "+entry.getValue()));
    }
}
