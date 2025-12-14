//Q5.Java Program using switch to implement a mini ATM simulation
import java.util.Scanner;
public class Q5{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int balance=sc.nextInt();
    System.out.println("Choose an option: 1.Withdraw 2.Check balance 3.Deposit 4.Get mini statement");
    int option=sc.nextInt();
    switch(option){
        case 1:
            System.out.println("Enter amount to withdraw:");
            int withdrawAmount=sc.nextInt();
            if(balance<=withdrawAmount)
                System.out.println("Insufficient balance");
            else{
                balance-=withdrawAmount;
                System.out.println("Withdrawn: "+withdrawAmount);
                System.out.println("Remaining balance: "+balance);
            }
            break;
            case 2:
                System.out.println("Available balance in your account:"+balance);
                break;
            case 3:
                System.out.println("Enter amount to deposit:");
                int depositAmount=sc.nextInt();
                balance+=depositAmount;
                System.out.println("Deposited: "+depositAmount+"in your account");
                break;
            case 4:
                System.out.println("Mini statement:");
                System.out.println("Current balance: "+balance);
                break;
            default:
                System.out.println("Invalid option selected");
        
    }
}
}