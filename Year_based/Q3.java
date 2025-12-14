//Q3.Java Program to check whether the first two digits and last two digits of a year are equal.
import java.util.Scanner;
public class Q3{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        int last=year%100;
        int first=year/100;
        if(first==last)
            System.out.println("The first two and last two digits of the given year are same");
        else
            System.out.println("The first two and last two digits of the given year are not same");
   
    }
}