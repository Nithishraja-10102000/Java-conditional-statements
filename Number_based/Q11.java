import java.util.Scanner;
public class Q11{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int first=a/100;
        if(first%2==0)
            System.out.println("First digit is even");
        else 
             System.out.println("First digit is odd");
 
}
}