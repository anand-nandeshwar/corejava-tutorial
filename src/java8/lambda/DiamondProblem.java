package java8.lambda;

import java8.functional.DiamondFunctionalInterface;
import java8.functional.GeneralFunctionalInterface;
import java8.functional.LambdaFunctionalInterface;

public class DiamondProblem extends DefaultMethodResolution implements GeneralFunctionalInterface, LambdaFunctionalInterface, DiamondFunctionalInterface {

    @Override
    public int performOperation(int param1, int param2) {
        return 0;
    }

    /**
     * If two interface contains the same methods then compiler will force to override the method
     * @param result
     */
    @Override
    public void useLambda(int result) {
        LambdaFunctionalInterface.super.useLambda(result);
    }

    @Override
    public void multiply(int a, int b) {
      System.out.println("GeneralFunctionalInterface multiply method overridden. Result:"+(a*b));
    }

    // Static method may only be called on its containing interface, it can not be overridden
    //@Override
    public void divide(int a, int b) {
        GeneralFunctionalInterface.divide(a, b);
    }

    public static void main(String[] args) {
        DiamondProblem diamondProblem = new DiamondProblem();
        diamondProblem.useLambda(100);
        diamondProblem.multiply(10, 20);
        // Static method may only be called on its containing interface, it can not be overridden
        diamondProblem.divide(20, 10);
        /**
         * If the same methods present in class as well interface then Class wins over interface if method not overridden in implementation class.
         * and implementation class method will be executed further. It's up to implementation class how overridden method is implemented
         *  DefaultMethodResolution add method called. Result:30
         * e.g., refer add method
         */
        diamondProblem.add(20, 10);
    }

}
