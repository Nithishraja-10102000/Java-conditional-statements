//Q18.Write a Java program to calculate water bill using slab rates (≤1000 liters free, next 2000 @ ₹5, above @ ₹10 per 1000 liters).
import java.util.Scanner;
public class Q18{   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter water consumption :");
        int consumption=sc.nextInt();
        int billAmount=0;

        if(consumption <= 1000){
            billAmount = 0;
        }
        else if(consumption <= 3000){
            billAmount = (consumption - 1000) * 5 ;
        }
        else{
            billAmount = (2000 * 5) + ((consumption - 3000) * 10);
        }

        System.out.println("Water bill amount: Rs " + billAmount);
    }
}