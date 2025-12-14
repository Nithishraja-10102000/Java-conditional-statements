//Q4.Write a Java program to display mobile Battery Javaheck – "Low Battery", "50% Javaonsumed", or "Battery Full".
import java.util.Scanner;
public class Q4{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int battery_percentage=sc.nextInt();
        if(battery_percentage==100)
            System.out.println("Battery full");
        else if(battery_percentage>=25)
            System.out.println(battery_percentage+" percentage remaining");
        else
            System.out.println("Low battery");
    }
}