//Q11.Write a Java program to apply discount based on purchase amount.
import java.util.Scanner;
public class Q11{   
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter purchase amount:");
        double purchaseAmount=sc.nextDouble();
        double discount=0.0;

        if(purchaseAmount >= 1000)
            discount = purchaseAmount * 0.10;
        else
            discount = purchaseAmount * 0.05;
        

        double finalAmount = purchaseAmount - discount;
        System.out.printf("Discount applied: %.2f\n", discount);
        System.out.printf("Final amount to be paid: %.2f\n", finalAmount);
    }
}