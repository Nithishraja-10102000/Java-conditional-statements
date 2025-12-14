//Q5.Write a Java program to check if temperature is above 100 (fever check).
import java.util.Scanner;
public class Q5{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int temperature=sc.nextInt();
        if(temperature>=100)
            System.out.println("High body temperature");
        else
            System.out.println("Normal body temperature");
    }
}