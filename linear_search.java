import java.util.Scanner;
public class JavaBasics{

// public static int linearSearch(int number[],int key){
//     for(int i=0;i<number.length;i++){
//         if(number[i]==key){
//             return i;
//         }
//     }
//     return -1;
// }

public static int linearSearch(String menu[],int key){
    for(int i=0;i<=menu.length;i++){
        if(menu[i]==key){
            return i;
        }
    }
    return -1;
}


    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);

    // int number[]={2,4,6,8,10,12,14,16};
    // int key=10;

    // int index= linearSearch(number,key);
    // if(index==-1){
    //     System.out.println("not found");
    // }else{
    //     System.out.println("key is at index:"+index);
    // }


    String menu[]={"samosa","dosa","idli","vada pav"};
    int key=2;
    int index=linearSearch(menu,key);
        if(index==-1){
            System.out.println("please order from the menu only...");
        }else{
            System.out.println("order is at index: "+index);
        }
    
    }
}