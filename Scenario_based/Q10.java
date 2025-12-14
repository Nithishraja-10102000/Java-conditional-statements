//Q10.Write a Java program to print "Stop / Ready / Go" based on traffic light color.
import java.util.Scanner;
public class Q10{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter traffic light color (Red/Yellow/Green):");
        String color=sc.nextLine().toLowerCase();
        if(color.equals("red"))
            System.out.println("Stop");
        else if(color.equals("yellow"))
            System.out.println("Ready");
        else if(color.equals("green"))
            System.out.println("Go");
        else 
            System.out.println("Invalid color entered");
        }
    }