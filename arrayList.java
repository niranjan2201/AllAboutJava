
import java.util.*;

public class arrayList{
    //Swapping of two numbers: 
    //  public static void swap(ArrayList<Integer> list,int idx1, int idx2){
        //         int temp = list.get(idx1);
        //         list.set(idx1,list.get(idx2));
        //         list.set(idx2, temp);
        //  }
    public static void main(String args[]){

        // ArrayList<Integer> list = new ArrayList<>();
        // ArrayList<String> list1 = new ArrayList<>();
        // ArrayList<Boolean> list2 = new ArrayList<>();
        
        // //Add Operation: 
        // list.add(1);
        // list.add(22);
        // list.add(34); // index 2

        // list1.add("Niranjan");
        // list1.add("Kartik");
        // list2.add(true);

        // System.out.println(list); //output : [1, 22, 34]
        // System.out.println(list1);
        // System.out.println(list2);

        //get Operation
        // int element = list.get(2);
        // System.out.println(element); // will return the valur at index 2 that is 34 

        //delete operation
        // System.out.println(list1); // [Niranjan, Kartik]
        // list1.remove(1);
        // System.out.println(list1); // [Niranjan]


        //set element at index
        // list.set(2, 25); // [1,22,34]
        // System.out.println(list); // [1,22,25] at index 2 

        
        //Size of an ArrayList
        // System.out.println(list.size());

        //         //printing Arraylist
        //         for(int i=0; i<=list.size();i++){
        //             System.out.print(list.get(i)+ " ");
        //         }
        //         System.out.println();

        

        //Reverse print 
                // ArrayList<Integer> listA = new ArrayList<>();

                // listA.add(1);
                // listA.add(11);
                // listA.add(22);
                // listA.add(33); 
                // listA.add(44);
                // listA.add(55);

                // for(int i=listA.size()-1 ; i>=0 ; i--){
                //     System.out.print(listA.get(i) + " ");
                // }
                // System.out.println();
        

        //maximum element
                // ArrayList <Integer> list = new ArrayList<>();
                // list.add(2);
                // list.add(5);
                // list.add(9);
                // list.add(6);
                // list.add(8);

                // int max = Integer.MIN_VALUE;
                // for(int i=0; i<list.size();i++){
                //     if( max<list.get(i)){
                //         max =list.get(i);
                //     }
                // }
                // System.out.println("The maximum Element is : "+ max);


    //Swapping of 2 numbers:
                // ArrayList <Integer> list = new ArrayList<>();
                // list.add(2);
                // list.add(5);
                // list.add(9);
                // list.add(6);
                // list.add(8);

                // int idx1=1; int idx2=3;
                // System.err.println(list);
                // swap(list,idx1,idx2);
                // System.out.println(list);

    //sorting an arraylist
                // ArrayList <Integer> list = new ArrayList<>();
                // list.add(2);
                // list.add(5);
                // list.add(9);
                // list.add(6);
                // list.add(8);

                // System.out.println(list);//list

                // Collections.sort(list); //ascending order
                // System.out.println(list);
        
                // Collections.sort(list,Collections.reverseOrder());//reverse order
                // System.out.println(list); 

    //MultiDimentional ArrayList<>
        // ArrayList <ArrayList<Integer>> mainList = new ArrayList<>();

        // ArrayList<Integer> list1 = new ArrayList<>();
        // ArrayList<Integer> list2 = new ArrayList<>();
        // ArrayList<Integer> list3 = new ArrayList<>();

        // for(int i=1 ; i<=5; i++){
        //     list1.add(i*1);
        //     list2.add(i*2);
        //     list3.add(i*3);
        // }

        // mainList.add(list1);
        // mainList.add(list2);
        // mainList.add(list3);

        // System.out.println(mainList);



//Pair Sum 1 : 
        //  ArrayList <Integer> list = new ArrayList<>();

        //         list.add(1);
        //         list.add(2);
        //         list.add(3);
        //         list.add(4);
        //         list.add(5);
        //         list.add(6);

        //         int target = 5;

        //         System.out.println(pairSum1(list,target));

        
    }     
    //Brute force: 
    // public static boolean pairSum1 (ArrayList<Integer> list, int target){

    //     for(int i= 0 ; i<list.size(); i++){
    //         for(int j=i+1; j<list.size(); j++){
    //             if(list.get(i) + list.get(j) == target){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;

    // }



    //2 pointer
    // public static boolean pairSum1(ArrayList<Integer> list , int target){

    //     int lp = 0;
    //     int rp = list.size() -1;

    //     while (lp != rp) {
    //         // case 1
    //         if(list.get(lp) + list.get(rp)== target){
    //             return true;
    //         }

    //         // case 2
    //         if(list.get(lp) + list.get(rp) < target){
    //             lp++;
    //         }else{
    //             // case 3
    //             rp--;
    //         }
    //     }
    //     return false;







    // }

}