import java.util.Scanner;

/*
hollow rhombus pattern:

    *****
   *   *
  *   *
 *****


*/
public class pattern{
public static void rhombus(int n ){
    // for lines
    for(int i=1;i<=n;i++){
        //for space
        for(int j=1; j<=(n-i);j++){
            System.out.print(" ");
        }
        // for stars same code as hollow square
        for(int j=1;j<=n;j++){
            if(i==1|| i==n|| j==1|| j==n){
                System.out.print("*");
            }else
            {
                System.out.print(" ");
            }
        }
        
          System.out.println();
        }      
    }


    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        rhombus(5);
    }
}