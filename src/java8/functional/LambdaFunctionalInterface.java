package java8.functional;

/**
 * Functional Interface is an interface that contains exactly one abstract method (SAM – Single Abstract Method).
 * It is primarily used to support Lambda Expressions and Method References.
 * It can Contain multiple default and static methods
 *
 *  @FunctionalInterface annotation is optional but enables compile-time validation.
 *  If you not declare the interface as a functional interface, it can still be used as a functional interface. if it contains exactly one abstract method.
 *  If you declare the interface as a functional interface, and if it does not satisfy the requirements of a functional interface, the compiler will generate an error.
 */
@FunctionalInterface
public interface LambdaFunctionalInterface extends DiamondFunctionalInterface{


    /**
     *If parent interface also contains the same method, then child interface overrides the parent's method.
     * It does not introduce a new abstract method
     * If you does not override the method, then parent method will be executed.
     */
    int performOperation(int param1, int param2);

    default void useLambda(int result) {
        System.out.println("Lambda expression operation result is:"+ result);
    }

    default void useLambda1(int result) {
        System.out.println("Lambda expression operation result is:"+ result);
    }

    /**
     * If a functional interface declares an abstract method such as equals(Object),
     * hashCode(), or toString(), which has the same signature as a public method of the Object class,
     * it does not count towards the Single Abstract Method requirement. This is a special exception in Java's functional interface rules
     *The main reason is that every Java object already inherits the methods of the Object class.
     */
    boolean equals(Object obj);
}
