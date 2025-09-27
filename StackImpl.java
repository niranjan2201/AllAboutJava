
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.*;

public class StackImpl{

    //Implementation of stack using Arraylist:
    static class Stackal{

        List<Integer> list = new ArrayList<>();

        public boolean isEmpty(){
            return list.size() == 0;
        }

        //push:
        public  void push(int data){
            list.add(data);
        }

        //pop:
        public  int pop(){
            if (isEmpty()) {
                return -1;
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }

        //peek:
        public  int peek(){
            if (isEmpty()) {
                return -1;
            }
            return list.get(list.size()-1);
        }
    }

//Stack using LinkedList:
    static class Node{
            int data;
            Node next;

            Node(int data){
                this.data= data;
                this.next=null;
            }
        }

    public static class StackLL {

        static Node head = null;

        public boolean isEmpty(){
            return head == null;
        }

        public void push(int data){
            Node newNode = new Node(data);

            if (isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next= head;
            head= newNode;
        }

        public int pop(){
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        public int peek(){
            if (isEmpty()) {
                return -1;
            }
            return head.data;
        }
        
    }

    public static void main(String[] args) {
        // Stackal s = new Stackal(); //using arraylist
    // StackLL s = new StackLL(); //using linkedlist
//    Stack<Integer> s = new Stack<>();//using collection frameworks
//     s.push(1);
//     s.push(2);
//     s.push(3);

//     // Peek the top element without popping
//     System.out.println("Top element = " + s.peek());


//     // Now print all elements while popping
//     while (!s.isEmpty()) {
//         System.out.println(s.peek());
//         s.pop();
//     }



  }
}
