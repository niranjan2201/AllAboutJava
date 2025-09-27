import java.util.Scanner;
public class JavaBasics{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

//print 
    //   1
    //   23
    //   456
    //   78910
int n=4;
int a=1;
//for line: line is i
    for(int i=1;i<=n;i++){
        //for no: no is j
        for(int j=1; j<=i; j++){
            System.out.print(a);
            a++;
        }
        System.out.println();
    }
}
}