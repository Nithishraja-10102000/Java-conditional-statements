//Q13.Write a Java program to display mobile battery status (full, moderate, low).
import java.util.Scanner;
public class Q13{   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int batteryPercentage=sc.nextInt();
        if(batteryPercentage >= 80 &&batteryPercentage <=100)
            System.out.println("Battery status: Full");
        else if(batteryPercentage >= 30)
            System.out.println("Battery status: Moderate");
        else
            System.out.println("Battery status: Low");
    }
}