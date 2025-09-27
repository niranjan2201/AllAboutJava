import java.util.Scanner;
public class Abstraction{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    //Abstract class
    // Horse h1 = new Horse();
    // h1.eat();
    // h1.walk();

    // Chicken c1 = new Chicken();
    // c1.eat();
    // c1.walk();


    // Static keyword
    // Student s1 = new Student();
    // s1.School_name="RPD";

    // Student s2 = new Student();
    // System.out.println(s2.School_name);

    // Student s3 = new Student();
    // s1.School_name="DYP";

    

    //Super Keyword
    Horse h1= new Horse();
   







}


//Abstract class..
//  abstract static class Animal{
//     void eat(){
//         System.out.println("Animals can eat anything..");
//     }

//     abstract void walk();
// }
// static class Horse extends Animal{
//     void walk(){
//         System.out.println("Horse walk on 4 legs..");
//     }
// }
// static class Chicken extends Animal{
//     void walk(){
//         System.out.println("Chicken walk on 2 legs..");
//     }
// }


// Static keyword
// class Student{
//     String name;
//     int roll;

//     static String School_name;

//     void setName(String name){
//         this.name=name;
//     }
//     String getName(){
//         return this.name;
//     }
// }


//Super Keyword
class Animal{
    Animal(){
        System.out.println("Animal Constructor is called...");
    }
}
class Horse extends Animal{
   
    Horse(){
        super();
        System.out.println("Horse Constructor is called...");
    }
}









}