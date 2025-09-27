import java.util.Scanner;
public class JavaBasics{

public static void printArray(int number[]){
    for(int i=0;i<number.length;i++){
        int start=i;
        for(int j=i;j<number.length;j++){
            int end=j;
            for(int k=start;k<=end;k++){
                System.out.println(number[k]+" ");
            }
            System.out.println();
        }
     System.out.println();
    }
}
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int number[]={2,4,6,8,10};
    printArray(number);
    }
}