package java8.lambda;

import java8.functional.LambdaFunctionalInterface;

/**
 * A Lambda Expression is used to provide the implementation of a functional interface.
 * It enables you to write cleaner and more concise code.
 *
 * Reduce boilerplate code compared with anonymous inner classes.
 */
public class LambdaExample {

    public static void main(String[] args) {
        System.out.println("Single Line Lambda Expression Example.");
        LambdaFunctionalInterface additionLambda =  Integer::sum;
        int x = additionLambda.performOperation(20, 30);
        additionLambda.useLambda(x);

        System.out.println("Multi param Lambda Expression Example.");
        LambdaFunctionalInterface multiParm = (a, b) -> a * b;
        int result = multiParm.performOperation(2, 30);
        multiParm.useLambda(result);

        System.out.println("Multi Line Lambda Expression Example.");
        LambdaFunctionalInterface multiLine = (a, b) -> {
            int sum = a + b;
            int product = a * b;
            return sum + product;
        };
        int multiLineResult = multiLine.performOperation(2, 30);
        multiLine.useLambda(multiLineResult);
        runnableExample();
    }

    static void runnableExample() {
         int finalLocalVariable = 10; // effectively final variable
        Runnable runnable = () -> System.out.println("Runnable Lambda Expression Example."+ finalLocalVariable);
        new Thread(runnable).start();
        //finalLocalVariable = 40; // This will cause a compilation error because finalLocalVariable is effectively final
    }
}
