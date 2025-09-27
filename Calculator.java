//Calculator using switch case;
import java.util.Scanner;
public class JavaBasics{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your 1st digit:");
    int a=sc.nextInt();
    System.out.println("Enter your 2nd digit:");
    int b=sc.nextInt();
    System.out.println("Enter your operator:");
    char operator=sc.next().charAt(0);

    switch(operator){
            case '+': System.out.println("the addition is :"+(a+b));
            break;
            case '-': System.out.println("the substraction is :"+(a-b));
            break;
            case '*': System.out.println("the multiplication is :"+(a*b));
            break;
            case '/': System.out.println("the division is :"+(a/b));
            break;
            default:System.out.println("MY CALCULATOR IS NOT ADVANCED!!!");
    }













    }
}
