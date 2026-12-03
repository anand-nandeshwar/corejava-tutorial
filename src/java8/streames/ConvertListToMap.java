package java8.streames;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Convert list into map
 */
public class ConvertListToMap {

    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Anand", "Engineering"));
        employeeList.add(new Employee("Joy", "Engineering"));
        employeeList.add(new Employee("Anand", "QA"));
        employeeList.add(new Employee("Ron", "IT"));

        Map<String, List<Employee>> map = employeeList.stream().
                collect(Collectors.groupingBy(Employee::getDeptName));
        System.out.println(map);
    }
}
