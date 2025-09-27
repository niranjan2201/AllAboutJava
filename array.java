import java.util.Scanner;
public class array{
 public static void main(String args[]){
 Scanner sc=new Scanner(System.in);
            int marks[]=new int[50];
            System.out.println("enter the marks of physics:");
            marks[0]=sc.nextInt();
            System.out.println("enter the marks of chemistry:");
            marks[1]=sc.nextInt();
            System.out.println("enter the marks of maths:");
            marks[2]=sc.nextInt();

            int percentage=(marks[0]+marks[1]+marks[2])/3;

            System.out.println("the percentage is: "+percentage+"%");

 
    }
}