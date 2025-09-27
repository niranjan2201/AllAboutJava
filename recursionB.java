public class recursionB{

    public static void PrintInc(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        PrintInc(n-1);
        System.out.println(n);
    }

    public static void PrintDec(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        PrintDec(n-1);
        
    }
    
    public static int Fact(int n){
        if(n==0){
            return 1;
        }
        int Fnm1 = Fact(n -1);
        int Fn = n* Fnm1;
        return Fn;
    }

    public static int PrintSun(int n){
        if(n==1){
            return 1;
        }
        int Snm1 = PrintSun(n -1);
        int Sn=n+Snm1;
        return Sn;
    }


    public static void main(String[] args) {
        
        int n=5;
        System.out.println(PrintSun(n));
        // System.out.println(Fact(n));
        // PrintDec(n);
        // PrintInc(n);

    }
}