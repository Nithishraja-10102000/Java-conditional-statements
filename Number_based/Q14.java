import java.util.Scanner;
public class Q14 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        if(a%3==0 && a%5==0)
            System.out.println("Given number is divisible by both 3 and 5");
        else
            System.out.println("Given number is not divisible by both 3 and 5");
    }
}
