package programs.memory;

import java.util.ArrayList;
import java.util.List;

public class HeapMemoryError {

    /**
     * This continuously allocates memory and retains references.
     *
     * Eventually, heap memory is exhausted.
     * @param args
     */
    public static void main(String[] args) {

        List<byte[]> list = new ArrayList<>();

        while (true) {
            list.add(new byte[1024 * 1024]);
        }
    }
}
