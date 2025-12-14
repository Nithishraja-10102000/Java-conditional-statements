//Q12.Write a Java program to show weather condition (cold, pleasant, hot, heatwave) based on temperature.
import java.util.Scanner;
public class Q12{   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double temp=sc.nextDouble();
        if(temp<12)
            System.out.println("Cold");
        else if(temp<16)
            System.out.println("Pleasent");
        else if(temp<24)
            System.out.println("Hot");
        else
                System.out.println("Heatwave");
    }
    }