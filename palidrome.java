import java.util.Scanner;
public class JavaBasics{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);


    System.out.println("Enter your string: ");
    String str= sc.nextLine();

    for(int i=0;i<str.length()/2;i++){
        int n=str.length();
        if(str.charAt(i)==str.charAt(n-i-1)){
            System.out.println("Your string is palidrome..");
        }else{
            System.out.println("Your string is not a palidrome..");
        }
    }


    }
}