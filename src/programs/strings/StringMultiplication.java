package programs.strings;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class StringMultiplication {

    public static void main(String[] args) {
        InputStreamReader inputStream = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStream);
        try {
            String input = bufferedReader.readLine();
            String[] numArray = input.split(" ");
            String num1 = numArray[0];
            String num2 = numArray[1];
            System.out.println("Product: " + multiply(num1, num2));
        }catch (Exception exception){
            System.out.println("Exception:"+exception.getMessage());
            throw new IllegalArgumentException("Invalid number provided for the operations.");
        }
    }

    static String multiply(String num1, String num2){
        // Handle edge cases where one of the numbers is "0"
        if ((num1.isEmpty() || num1.equals("0"))
                || (num2.isEmpty() || num2.equals("0")))
            return "0";

        int resultLength = num1.length() + num2.length();
        int[] result = new int[resultLength]; // Array to store the result
        // Multiply each digit from num1 with each digit from num2
        for (int i = num1.length()-1; i >=0 ; i--){
            for (int j = num2.length()-1; j>=0; j--){
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int sum = mul + result[i + j + 1]; // Add to previous stored value
                result[i + j + 1] = sum % 10; // Store unit place
                result[i + j] += sum / 10; // Carry to next position
            }
        }
        return getResult(result);
    }

    static String getResult(int[] result){
        // Convert result array to string
        StringBuilder sb = new StringBuilder();
        for (int num : result) {
            if (!(sb.length() == 0 && num == 0)) { // Skip leading zeros
                sb.append(num);
            }
        }

        return sb.toString();
    }
}
