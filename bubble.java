// import java.util.Collections;// for reversed array
import java.util.Arrays;

public class bubble{

public static void bubblesort(int arr[]){
    // no of turns:
    for (int turn=0;turn<arr.length-1;turn++){
        for(int j=0;j<arr.length-1-turn;j++){
            if(arr[j]>arr[j+1]){
                //swap
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
}






public static void printarr(int arr[]){
    for( int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
}

    public static void main(String args[]){
        // Scanner sc=new Scanner(System.in);
       int arr[]={5,4,1,3,2};
        // bubblesort(arr);
        Arrays.sort(arr);
        // Arrays.sort(arr,Collections.reverseOrder());// for reversed array
        printarr(arr);

    }
}