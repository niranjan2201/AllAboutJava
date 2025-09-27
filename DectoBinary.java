// decimal to binary conversion:
// import java.util.Scanner;
public class JavaBasics{

public static void decToBin(int num){
    int myNum=num;
    int pow=0;
    int binNum=0;
    while(num>0){
        int lastDigit=num%2;
        binNum=binNum+(lastDigit*(int)Math.pow(10,pow));
        pow++;
        num=num/2;  
    }
    System.out.println("binary of"+myNum+"="+binNum);
}
    public static void main(String args[]){
    // Scanner sc=new Scanner(System.in);
    decToBin(11);
    }
}