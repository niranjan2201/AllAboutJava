// import java.util.Scanner;
public class Str{
    public static void main(String args[]){
    // Scanner sb = new Scanner(System.in);

    StringBuilder sb = new StringBuilder("");
    for(char ch='a'; ch<='z'; ch++){
        sb.append(ch);
    }
    System.out.println(sb);
    }
}
// output: a to z;