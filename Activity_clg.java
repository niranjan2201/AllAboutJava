// import java.util.Scanner;
class Bank{
    public void getRateOfInterest(){
        System.out.println("The interest of bank is: 00.00%");
    }
}
class SBI extends Bank{
    @Override
    public void getRateOfInterest(){
        System.out.println("the interest of SBI is: 08.00%");
    }
}
class ICICI extends Bank{
    @Override
    public void getRateOfInterest(){
        System.out.println("the interest of ICICI is: 10.00%");
    }
}

public class Activity_clg{
    public static void main(String args[]){
        // Scanner sc=new Scanner(System.in);
            Bank sbi=new SBI();
            Bank icici=new ICICI();

            sbi.getRateOfInterest();
            icici.getRateOfInterest();

    }
}