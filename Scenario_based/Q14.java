//Q14.Write a Java program to assign ticket price based on passenger age (child, adult, senior).
import java.util.Scanner;
public class Q14{   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter passenger age:");
        int age=sc.nextInt();
        int ticketPrice=0;

        if(age< 12)
            ticketPrice = 5;
        else if(age <= 59)
            ticketPrice = 10; 
        else
            ticketPrice = 7; 
System.out.println("Ticket price: " + ticketPrice);

    }
}