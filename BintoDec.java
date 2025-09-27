// decimal to binary conversion:
// import java.util.Scanner;
public class BintoDec{

public static void BintoDec(int BinNum){
    int myNum=BinNum;
    int pow=0;
    int decNum=0;
    while(BinNum>0){
        int lastDigit=BinNum%2;
        decNum=decNum+(lastDigit*(int)Math.pow(2,pow));
        pow++;
        BinNum=BinNum/10;  
    }
    System.out.println("decimal of"+myNum+"="+decNum);
}
    public static void main(String args[]){
    // Scanner sc=new Scanner(System.in);
    BintoDec(101);
    }
}