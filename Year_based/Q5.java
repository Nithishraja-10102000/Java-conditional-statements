//Q5.Write a Java Program to check whether a given year and month combination is valid and print the number of days in that month (consider leap years for February).
import java.util.Scanner;
public class Q5{    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        int month=sc.nextInt();
        int days=0;
        int leap=0;
        
        if((year%400==0) || (year%4==0 && year%100!=0)){
            leap++;
        }

        switch(month){
            case 1,3,5,7,8,10,12: 
                days=31;
                break;
            case 4,6,9,11:
                days=30;
                break;
            case 2:
                if(leap==1)
                    days=29;
                else
                    days=28;
                break;
            default:
                System.out.println("Invalid month");
                
        }
        System.out.println("Number of days: "+days);
    }
}