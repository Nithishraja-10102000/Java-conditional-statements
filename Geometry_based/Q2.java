//Q2. Java Program to check whether a triangle is right-angled or not
import java.util.Scanner;
public class Q2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a==90 || b==90 || c==90)
            System.out.println("Right angled triangle");
        else
            System.out.println("not a right angled triangle");
    }
}
