import java.util.Scanner;
public class Q20 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        char a=sc.next().charAt(0);
        int b=(int)a;
        if(b%2==0)
            System.out.println("ASCII value of given character"+a+" is Even");
        else
            System.out.println("ASCII value of given character"+a+" is Odd");
    }
}


