import java.util.Scanner;
public class Q17 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int a_last=a%10;
        int b_last=b%10;
        if(a_last==b_last)
            System.out.println("The two given numbers have the same last digit");
        else
           System.out.println("The two given numbers have the different last digit");

        

    }
    
}
