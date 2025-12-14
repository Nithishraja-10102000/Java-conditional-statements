//Q1.Java Program to Arithmetic Calculator using switch case Statements
import java.util.Scanner;
public class Q1{    
    public static void main(String[] args) {  
        Scanner sc=new Scanner(System.in);

        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Enter an operator (+, -, *, /): ");
        char operator=sc.next().charAt(0);
        int result;
        switch(operator) {
            case '+':
                result = a + b;
                System.out.println(a + " + " + b + " = " + result);
                break;
            case '-':
                result = a - b;
                System.out.println(a + " - " + b + " = " + result);
                break;
            case '*':
                result = a * b;
                System.out.println(a + " * " + b + " = " + result);
                break;
            case '/':
                if(b != 0) {
                    result = a / b;
                    System.out.println(a + " / " + b + " = " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Error: Invalid operator");
                break;
        }
    }  
}