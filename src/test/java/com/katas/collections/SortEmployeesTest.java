package com.katas.collections;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

class SortEmployeesTest {

    static List<Employee> employees;

    @BeforeAll
    static void doBeforeAll() {
        employees = List.of(
            new Employee("Mike", 100_000.00),
            new Employee("Jim", 110_200.00),
            new Employee("Susan", 105_070.00),
            new Employee("Jill", 122_350.00),
            new Employee("Sam", 170_500.00)
        );
    }

    @Test
    void shouldSortFiveEmployees() {
        SortEmployees emp = new SortEmployees();
        List<Employee> sorted = emp.sortEmployees(employees);
    }
}
