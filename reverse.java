

// reverse no code:

import java.util.Scanner;
public class JavaBasics{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);

    System.out.println("Enter your no:");
    int n=sc.nextInt();

    while(n>0){
        int digit=n%10;
        System.out.print(digit);
        n=n/10;
    
    }


    }
}   