//Q5. Java Program to check whether three sides form a valid triangle
import java.util.Scanner;
public class Q5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a<=60 && b<=60 && c<=60)
            System.out.println("Valid triangle");
        else
            System.out.println("Not a valid triangle");
    }
}