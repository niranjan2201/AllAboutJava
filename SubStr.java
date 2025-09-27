import java.util.Scanner;
public class SubStr{

// public static String Substring(String Word, int S_I, int E_I){
//     String Substring="";
//     for(int i=S_I; i<=E_I;i++){
//          Substring += Word.charAt(i);
//     }
//     return Substring;
// }

// public static void lar_str(){
//     String fruits[]={"Apple","Mango","Banana"};

//     String largest=fruits[0];
//     for(int i=1; i<=fruits.length; i++){
//         if(largest.compareTo(fruits[i])<0){
//             largest=fruits[i];
//         }

//     }



// }
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
    // String Word="Helloworld";
    // System.out.println(Substring(Word, 0,5));

        // System.out.println(lar_str(largest));




    // print largest string
    String fruits[]={"Apple","Mango","Banana"};
    String largest=fruits[0];
    for(int i=1; i<=fruits.length; i++){
        if(largest.compareTo(fruits[i])<0){
            largest=fruits[i];
        }

    }
        System.out.println(largest);
    }
}

