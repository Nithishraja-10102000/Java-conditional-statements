//Q17.Write a Java program to assign different ticket prices based on day of the week (weekday/weekend).
import java.util.Scanner;
public class Q17{   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter day number:");
        int day=sc.nextInt();
        int ticketPrice=0;

        
        switch(day){
            case 1,2,3,4,5:
                ticketPrice = 10;
                System.out.println("Ticket price on weekday: Rs" + ticketPrice);
                break;
            case 6,7:
                ticketPrice = 15;
                System.out.println("Ticket price on weekend: Rs" + ticketPrice);
                break;
            default:
                System.out.println("Invalid day number.");
                break;
        }

    

    }
}