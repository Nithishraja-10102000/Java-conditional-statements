//Q5. Java Program to check whether two characters are equal or not
import java.util.Scanner;
public class Q5{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        double a=sc.next().charAt(0);
        double b=sc.next().charAt(0);
        if(a==b)
            System.out.println("Two characters are equal");
        else
            System.out.println("Two characters are not equal");
    }
}

 
