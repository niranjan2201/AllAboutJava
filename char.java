import java.util.Scanner;
public class JavaBasics{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

//print 
    //   A
    //   BC
    //   DEF
    //   GHIJ
int n=4;
char ch='A';
    for(int line=1;line<=n;line++){
        for(int chs=1; chs<=line; chs++){
            System.out.print(ch);
            ch++;
        }
        System.out.println();
    }
}
}