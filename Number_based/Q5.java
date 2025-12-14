import java.util.Scanner;
public class Q5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a= sc.nextInt();
        if(a/100!=0 && a/1000==0)
            System.out.println("3 Digit Number");
         else 
            System.out.println("Not a 3 Digit Number");
    }
    }