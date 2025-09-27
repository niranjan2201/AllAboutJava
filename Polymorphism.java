import java.util.Scanner;
public class Polymorphism{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);


    // // Method OverLoading..
    // Calculator c1=new Calculator();
    // System.out.println(c1.sum(2,4));
    // System.out.println(c1.sum(2,4,6));
    // System.out.println(c1.sum((float)2.2,(float)4.5));

    //Method OverRiding ...
    Dog D1=new Dog();
    D1.eat();

    


    }
}

// //Method Overloading
// class Calculator{
//     int sum(int a, int b){
//         return a+b;
//     }
//     float sum(float a,float b){
//         return a+b;
//     }
//     int sum(int a,int b,int c){
//         return a+b+c;
//     }
// }


//Method OverRiding 
 class Animal{
    void eat(){
        System.out.println("Eat Anything....");
    }
 }
 class Dog extends Animal{
    void eat(){
        System.out.println("Eat Meat....");
    }
 }