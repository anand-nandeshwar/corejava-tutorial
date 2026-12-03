package strings;

public class StringMethods {

    public static void main(String[] args) {
        stringJoin();
        chars();
        isBlank();
    }

    // Joins multiple strings with a specified delimiter.
    static void stringJoin(){
        String result = String.join("-", "Java", "8", "Features");
        System.out.println("Join(): "+result); // O
    }

   // Returns an IntStream of Unicode characters (code points).
    static void chars(){
        "hello".chars().forEach(c -> System.out.print("Chars():"+ (char) c + " "));
    }

    static void isBlank(){
        System.out.println("isBlank() with whitespace: "+"   ".isBlank());  // true
        System.out.println("isBlank() with characters: "+"Hello".isBlank()); // false
        System.out.println("isEmpty() with whitespace: "+"  ".isEmpty());  // false
    }
}
