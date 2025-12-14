//Q1.Write a Java Program to calculate different discount for different Bill amount
import java.util.Scanner;
public class Q1{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        double billamount=sc.nextDouble();
        int discount_percentage=sc.nextInt();
        double discount_amount=(billamount/100)*discount_percentage;
        System.out.println("Discount amount:"+discount_amount);
    }
}

