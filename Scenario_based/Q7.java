//Q7.Write a Java program to calculate electricity bill using slab rates (0–100 free, 101–300 = ₹5/unit, >300 = ₹10/unit) and apply surcharge if consumption exceeds 500 units.
import java.util.Scanner;
public class Q7{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int units=sc.nextInt();
        if(units<=100)
            System.out.println("Units consumed "+units+" amount: No bill amount");
        else if(units>=101 && units<=300)
            System.out.println("Units consumed "+units+ " amount:"+(units*5));
        else if(units>300)
            System.out.println("Units consumed "+units+" amount: "+(units*10));
        else
            System.out.println("Units consumed "+units+" amount: "+((units*10)+200));
    }
}