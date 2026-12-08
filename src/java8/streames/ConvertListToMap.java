package java8.streames;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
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
        map.forEach((key, value) -> {
            System.out.println(key);
            value.forEach(employee -> System.out.println(employee.getEmpName()));
        });

        Function<Employee, String> keyMapper = Employee::getEmpName;
        Function<Employee, Integer> valueMapper = e -> e.getEmpName().length();
        Map<String, Integer> map1 = employeeList.stream().collect(Collectors.toMap(keyMapper, valueMapper, (e1, e2) -> e1));
        System.out.println(map1);

    }
}
