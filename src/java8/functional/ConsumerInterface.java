package java8.functional;

import SampleModels.Employee;

import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * The Consumer<T> The Consumer is a predefined functional interface introduced in Java 8 and available in the java.util.function package.
 * It accepts a single input argument and performs an operation without returning a result.
 */
public class ConsumerInterface {

    public static void main(String[] args) {
        // Create a Consumer that prints the input string
      Consumer<String> printConsumer = (input)
              -> {System.out.println("Input: " + input);};

        // Use the Consumer to accept a string and perform the operation
        printConsumer.accept("Hello, World!");

        consumerExample();
    }

    /**
     * The andThen() method allows you to combine two Consumer implementations and execute them sequentially using the same input.
     *  If the first Consumer throws an exception, execution stops immediately. The second Consumer will not execute.
     */
    static void consumerExample() {
        Employee employee = new Employee("Anand", "Engineering", 1);
        // Create a Consumer that prints the employee's name and department
        Consumer<Employee> employeeConsumer = (emp) -> {
            System.out.println("Employee Name: " + emp.getName());
            throw new RuntimeException("Exception in first consumer");
        };

        Consumer<Employee> employeeConsumer1 = (emp) -> {
            System.out.println("Employee Department: " + emp.getDeptName());
        };
        // Use the Consumer to accept an employee and perform the operation
        try {
            employeeConsumer.accept(employee);
        } catch (RuntimeException e) {
            System.out.println("Exception caught in first consumer");
        }
        employeeConsumer1.accept(employee);
        System.out.println("After andThen() method");
        Consumer<Employee> andThen = employeeConsumer.andThen(employeeConsumer1);
        andThen.accept(employee);
    }
}
