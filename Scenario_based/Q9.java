//Q9.Write a Java program to check if withdrawal amount ≤ balance and is a multiple of 100 (ATM Withdrawal Validation).
import java.util.Scanner;
public class Q9{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        double balance=5000.0;
        System.out.println("Enter withdrawal amount:");
        double withdrawalAmount=sc.nextDouble();
        if(withdrawalAmount <= balance && withdrawalAmount % 100 == 0){
            System.out.println("Withdrawal successful. Please collect your cash.");
        } else {
            if(withdrawalAmount > balance)
                System.out.println("Insufficient balance.");
            else if(withdrawalAmount % 100 != 0)
                System.out.println("Withdrawal amount must be a multiple of 100.");
        }
    }
}