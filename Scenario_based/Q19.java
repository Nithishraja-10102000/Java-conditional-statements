//Q19.Write a Java program to display mobile data usage alert – "Low Data", "Half Javaonsumed", or "Data Over" based on usage.
import java.util.Scanner;
public class Q19{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter mobile data usage out of 1500 mb:");
        int dataUsage=sc.nextInt();
        
        if(dataUsage<=1500)
            System.out.println("Data Over");
        else if(dataUsage>1400)
            System.out.println("Low data");
        else if(dataUsage>750)
            System.out.println("Half data consumed");


        }
}