import java.util.Scanner;
public class Q16 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        if(a%2==0 && a%5==0 && a%8!=0)
            System.out.println("Given number is divisible by both 2 and 5");
        else
            System.out.println("Given number is  not divisible by both 2 and' 5");
    }
}

