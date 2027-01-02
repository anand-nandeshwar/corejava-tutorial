package java8.lambda;

public class SwitchCase {

    public static void main(String[] args) {
        double a = 10;
        double b =20;
        double result = a +b;
        switch ("add"){
            case "add":
                result = a + b;
                System.out.println("Addition => "+result);
                break;
            case "sub":
                result = a - b;
                System.out.println("Subtraction => "+result);
                break;
            case "mul":
                result = a * b;
                System.out.println("Multiplication => "+result);
            default:
                System.out.println("Invalid operation");
        }
    }
}
