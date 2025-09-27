import java.security.PublicKey;

public class RecursionBasics{


    // Print Numbers from n to 1 in Decresing order....
    public static void PrintDec(int n){
            
            if(n==1){
                System.out.println(n + " ");
                return;
            }
            System.out.print(n + " ");
            PrintDec(n-1);   
    }

    // Print Numbers from n to 1 in incresing order....
    public static void PrintInc(int n){
        if(n==1){
            System.out.print(n+ " ");
            return;
        }
        PrintInc(n-1);
        System.out.print(n+ " ");
    }

    public static int Fact(int n ){
        if (n == 0) {
            return 1;
        }
        int Fnm1 = Fact(n - 1); 
        int Fn = n * Fnm1;     
        return Fn;
    }

    public static int CalCulateSum(int n){
        if (n == 1) {
            return 1;
        }
        int Snm1 = CalCulateSum(n - 1); 
        int Sn = n + Snm1;     
        return Sn;
    }

    public static int FirstOccurance(int arr[], int key , int i){
        if(i== arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return FirstOccurance(arr, key, i+1);
    }

    public static int LastOccurance(int arr[] ,int key , int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = LastOccurance(arr,key,i+1);
        if(isFound== -1 && arr[i]==key){
            return i;
        }
        return isFound;
    }

    public static boolean isSorted(int arr[],int i){

        if(i==arr.length-1){
            return true;
        }
        if (arr[i]> arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }

    public static int FibonacciNum(int n){

        //Base Case
        if( n==0 || n==1){
            return n;
        }

        int Fnm1=FibonacciNum(n-1);
        int Fnm2=FibonacciNum(n-2);

        int Fn=Fnm1+Fnm2;

        return Fn;
    }

    public static void main (String args[]){
        // int n=10;

        // System.out.println("Print Numbers from n to 1 in Decresing order....");
        // PrintDec(n);

        // System.out.println();

        // System.out.println("Print Numbers from n to 1 in Incresing order....");
        // PrintInc(n);



        // System.out.println("The factorial Of N is...: ");
        // int n = 5;
        // int result = Fact(n);     
        // System.out.println(result);

        // System.out.println("The Sum  Of N  Natural Number is...: ");
        // int n=5;
        // int Sum=CalCulateSum(n);
        // System.out.println(Sum);


        // First Occurance:
        // int arr[]={8,3,2,1,5,6,7,5,9,12};
        // System.out.println(FirstOccurance(arr, 5, 0));
        // in place of i if i put 0 then it will start to count the index from 0 and get the index of key from 0  // output 4
        // in place of i if i put 5 then it will start to count the index from 5 and get the index of key from 5  // output 7

        // Last Occurance:
        // int arr[]={8,3,2,1,5,6,7,5,3,12};
        // System.err.println(LastOccurance(arr, 5, 0));

        // Array is sorted or not
        // int arr[]={1,5};
        // System.out.println(isSorted(arr, 0));


        //Fibonacci Number:
        System.out.println(FibonacciNum(0));
        System.out.println(FibonacciNum(1));
        System.out.println(FibonacciNum(2));
        System.out.println(FibonacciNum(3));
        System.out.println(FibonacciNum(4));
        System.out.println(FibonacciNum(5));
        System.out.println(FibonacciNum(6));
        System.out.println(FibonacciNum(7));
        System.out.println(FibonacciNum(8));










    }
}
