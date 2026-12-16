package com.katas.collections;

import java.util.List;
import java.util.Comparator;

public class SortEmployees {

    /**
     * Given a list of Employee records, sort them by salary in ascending
     * order, then by name in ascending order when salaries are equal.
     * @param employees A list of Employee records to be sorted.
     * @return a list of Employee records sorted by salary in ascending order, then by name in ascending order when salaries are equal.
     */
    public List<Employee> sortEmployees(List<Employee> employees) {
        return employees.stream()
                .sorted(
                        Comparator.comparingDouble(Employee::salary)
                                .thenComparing(Employee::name)
                )
                .toList();
    }
}
