//Q20.Write a Java program to Javaheck if vehicle speed exceeds 100 km/h.("Over-speeding! Fine imposed.","Speed iswithin limit")
import java.util.Scanner;
public class Q20{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter vehicle speed in km/h:");
        int speed=sc.nextInt();
        
        if(speed>100)
            System.out.println("Overspeed Fine imposed.");
        else
            System.out.println("Speed is within limit");
    }
}