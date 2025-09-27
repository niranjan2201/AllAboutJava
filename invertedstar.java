import java.util.Scanner;
public class JavaBasics{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

//print 
        // ****
        // ***
        // **
        // *
int n=5;
    for(int line=1;line<=n;line++){
        for(int star=1; star<=(n-line+1); star++){
            System.out.print("*");
        }
        System.out.println();
    }
}
}