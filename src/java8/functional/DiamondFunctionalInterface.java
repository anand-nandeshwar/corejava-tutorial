package java8.functional;

/**
 * If two interface contains the same methods then child will be override the method
 * if two interface contains different abstract methods then compiler will throw an error for functional interface violation.
 */
@FunctionalInterface
public interface DiamondFunctionalInterface /*extends GeneralFunctionalInterface*/{

    int performOperation(int param1, int param2);

    default void useLambda(int result) {
        System.out.println("Lambda expression operation result from DiamondFunctionalInterface is:"+ result);
    }
}
