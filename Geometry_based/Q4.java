//Q4. Java Program to check whether the sum of three angles forms a valid triangle.
import java.util.Scanner;
public class Q4{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int sum=a+b+c;
        if(sum<=180)
            System.out.println("Valid triangle");
        else
            System.out.println("Not a valid triangle");
    }
}