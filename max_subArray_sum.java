import java.util.Scanner;
public class JavaBasics{

public static void max_subArray_sum(int number[]){
    int currSum=0;
    int maxSum=Integer.MIN_VALUE;

    for(int i=0;i<number.length;i++){
        int start=i;
        for(int j=i;j<number.length;j++){
            int end=j;
            currSum=0;
            for(int k=start;k<=end;k++){
                // System.out.println(number[k]+" ");
                currSum+=number[k];
            }
            System.out.println(currSum);
            if(maxSum<currSum){
                maxSum=currSum;
            }
        }
    //  System.out.println();
    }
    System.out.println("max sum = "+maxSum);
}
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int number[]={2,4,6,8,10};
    // printArray(number);
    max_subArray_sum(number);
    }
}