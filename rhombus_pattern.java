import java.util.Scanner;

/*
rhombus pattern:

    *****
   *****
  *****
 *****


*/
public class pattern{
public static void rhombus (int n){
    for(int i=1;i<=n;i++){
        //for space
        for(int j=1;j<=n-i;j++){
             System.out.print(" ");
        }
        //for stars
        for(int j=1;j<=n;j++){
             System.out.print("*");
        }
                System.out.println();
    }
}

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        rhombus(5);
    }
}