// Simple Calculator

// Mini Project
import java.util.Scanner; 

class Calculator {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("-------------------------------Simple Calculator-----------------------------------------");

        System.out.println("Enter your first digit: ");
        double num1 = sc.nextDouble();

        System.out.println("Enter your second digit: ");
        double num2 = sc.nextDouble();

        System.out.println("Choose your operator: (+, -, *, /, %)");
        char oper = sc.next().charAt(0);

        double result = switch (oper) {
            case '+' -> num1 + num2;
            case '-' -> num1 - num2;
            case '*' -> num1 * num2;
            case '/' -> {
                if(num2 == 0){
                    System.out.println("Can not divide by Zero");
                    yield Double.NaN;
                }else {
                    yield num1/num2;
                }
            }
            case '%' -> {
                if(num2 == 0){
                    System.out.println("Can not divide by Zero");
                    yield Double.NaN;
                }else {
                    yield num1%num2;
                }
            }
            default -> {
                System.out.println("Invalid Choice");
                yield Double.NaN;
            }
        };
        System.out.println(num1 + " " + oper + " " + num2 + " = " + result);
        sc.close();
    }
}