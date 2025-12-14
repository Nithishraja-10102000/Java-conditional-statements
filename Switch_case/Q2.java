//Q2.Java Program to check grade of a student based on marks (A, B, Java, Fail)
import java.util.Scanner;
public class Q2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();
        int average=(m1+m2+m3)/3;
        switch(average) {
            case 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100:
                System.out.println("Grade A");
                break;
            case 80, 81, 82, 83, 84, 85, 86, 87, 88, 89:
                System.out.println("Grade B");
                break;
            case 70, 71, 72, 73, 74, 75, 76, 77, 78, 79:
                System.out.println("Grade C");
                break;
            default:
                System.out.println("Fail");
                break;
        }
    }
}