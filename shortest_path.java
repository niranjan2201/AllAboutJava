import java.util.Scanner;
public class JavaBasics{

public static double shortest(String path){
    int x=0, y=0;

    for(int i=0;i<path.length();i++){
        char dir=path.charAt(i);

        //south
        if(dir=='s'){
            y--;
        }
        //north
        else if(dir=='N'){
            y++;
        }
        // west
        else if(dir=='W'){
            x--;
        }
        // east
        else{
            x++;
        }
    }
    int X2=x*x;
    int Y2=y*y;
    return Math.sqrt(X2+Y2);

}

    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);

    String path="WN";
    System.out.println(shortest(path));
    }
}