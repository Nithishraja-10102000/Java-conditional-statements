//Q8.Write a Java program to check if an entered PIN matches the stored ATM PIN before allowing withdrawal.
import java.util.Scanner;
public class Q8{    
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int storedPIN=1234;
        System.out.println("Enter your ATM PIN:");
        int enteredPIN=sc.nextInt();
        if(enteredPIN==storedPIN){
            System.out.println("PIN matched. You can proceed with withdrawal.");
        } else {
            System.out.println("Incorrect PIN. Access denied.");
        }
    }
}