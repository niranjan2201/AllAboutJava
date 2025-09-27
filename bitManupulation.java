import java.util.*;

public class bitManupulation {
    public static void OddOrEven(int num){
    int bitMask = 1;
    if( (num & bitMask )== 0){
        System.out.println("even number");
    }else{
        System.out.println("Odd Number");
    }
    }

    public static int getIthBit(int n , int i){
        int bitMask= 1<<i;
        if((n& bitMask) == 0 ){
            return 0;
        }else   {
            return 1;
        }
    }

    public static int setIthBit(int n , int i){
        int bitMask= 1<< i;
        return n | bitMask;
    }

    public static int clearIthBit(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
     public static void main(String args[]){
     
        // OddOrEven(3);
        // OddOrEven(12);
        // OddOrEven(56);
    
        // System.out.println(getIthBit(10, 2));

        System.out.println(clearIthBit(10, 2));
    }
}

