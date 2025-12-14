import java.util.Scanner;
public class Q18{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>=0 && a<=9)
            System.out.println("Single digit");
        else if(a>=10 && a<=99)
             System.out.println("Two digit");
        else 
            System.out.println("Three digit");
    }
}

