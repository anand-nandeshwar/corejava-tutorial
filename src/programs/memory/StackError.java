package programs.memory;

public class StackError {

    public static void main(String[] args) {

        callMethod();
    }

    /**
     * The method keeps calling itself without returning.
     *
     * Eventually, the thread stack is exhausted.
     */
    static void callMethod() {
        callMethod();
    }
}
