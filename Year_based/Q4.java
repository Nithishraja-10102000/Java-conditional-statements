//Q4.Java Program to check whether two given years have the same last digit.
import java.util.Scanner;
public class Q4{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int year1=sc.nextInt();
        int year2=sc.nextInt();
        int last1=year1%10;
        int last2=year2%10;
        if(last1==last2)
            System.out.println("Two given years have the same last digit");
        else
            System.out.println("Two given years have the different last digit");
    }
}