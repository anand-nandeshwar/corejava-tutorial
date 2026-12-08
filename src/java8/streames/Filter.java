package java8.streames;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Filter {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("anand", "banana", "cat", "dog", "elephant", "fish", "goat", "hat", "cream", "jaguar");

        /**
         * filter() selects names starting with "c".
         * map() converts matching names to uppercase.
         * forEach() prints the results.
         */
        list.stream().filter(s->s.startsWith("c"))
                .map(String::toUpperCase)
                .forEach(System.out::println);

    }

    static List<Employee> filterEmployeeByDept(List<Employee> employeeList, String deptName){

        Predicate<Employee> deptPredicate = employee ->
                employee.getDeptName().equals(deptName);

        return employeeList.stream().filter(deptPredicate).toList();
    }
}
