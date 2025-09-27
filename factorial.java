
// factorial code:
// import java.util.Scanner;
// public class JavaBasics{


// public static int factorial(int n){
//     int f=1;
//     for(int i=1; i<=n; i++){
//         f=f*i;
//     }
//     return f;
// }

//     public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);

//     System.out.println(factorial(6));


//     }
// }





// binomial factorial code:
import java.util.Scanner;
public class factorial{


public static int factorial(int n){
    int f=1;
    for(int i=1; i<=n; i++){
        f=f*i;
    }
    return f;
}
public static int bincoeff(int n, int r){
    int fact_n= factorial(n);
    int fact_r=factorial(r);
    int fact_nmr=factorial(n-r);

    int bincoeff=fact_n / (fact_r*fact_nmr);
    return bincoeff;

}

    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);

    System.out.println(bincoeff(5,2));


    }
}