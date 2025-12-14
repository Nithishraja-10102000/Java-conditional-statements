import java.util.Scanner;
public class Q12{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int last=a%10;
        if(last%2==0)
            System.out.println("Last digit is even");
        else
             System.out.println("Last digit is odd");
 
}
}