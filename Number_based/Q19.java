import java.util.Scanner;
public class Q19 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int product=a*b;
        if(product>0)
            System.out.println("Product of two numbers is positive");
        else if(product<0)
            System.out.println("Product of two numbers is negative");
        else 
            System.out.println("Product of two numbers is zero");
    }
}

