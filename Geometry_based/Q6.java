//Q6. Write a Java Program to check whether four sides form a square or rectangle.
import java.util.Scanner;
public class Q6{    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        if(a==b && b==c && c==d){
            System.out.println("The sides form a Square");
        }
        else if(a==c && b==d){
            System.out.println("The sides form a Rectangle");
        }
        else{
            System.out.println("The sides do not form a Square or Rectangle");
        }
    }
}