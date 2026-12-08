package java8.functional;

public interface GeneralFunctionalInterface {

    void multiply(int a, int b);

    static void divide(int a, int b) {
        System.out.println("GeneralFunctionalInterface divide method called. Result:"+(a/b));
    }

    default void add(int a, int b) {
        System.out.println("GeneralFunctionalInterface add method called. Result:"+(a+b));
    }
}
