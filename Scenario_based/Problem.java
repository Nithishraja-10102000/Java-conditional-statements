import java.util.Scanner;
public class Problem{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int col=sc.nextInt();
        int tree_no=sc.nextInt();
        int last=rows*(col-1);
        int first=rows*2;
        
        if(tree_no>=last && tree_no<(last-rows))
            System.out.println("Its a mango");
        else if(tree_no>=first && tree_no<(first-rows))
            System.out.println("Its a mango");
        else 
            System.out.println("No");
        
    }
    
}