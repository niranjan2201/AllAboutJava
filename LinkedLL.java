import java.util.*;
import java.util.Collections;
import java.util.LinkedList;

public class LinkedLL {
    public class Node {
        int Data;
        Node next;

        Node(int Data){
            this.Data = Data;
            this.next= null;
        }
    }
    public static Node head;
    public static Node tail;

    public static void print() {
        Node temp = head;
        while(temp != null){
            System.out.print(temp.Data +"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void addFirst(int Data){
        Node newNode = new Node(Data);

        if(head == null){
            head=tail=newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public void addLast(int Data){
        Node newNode = new Node(Data);
        if(tail == null){
            head = tail = newNode ;
            return;
        }
        tail.next = newNode;
        tail= newNode;
    }
    public static void reverseLL(){
        Node prev = null;
        Node curr = head ;
        Node Next;

        while (curr != null) {
            Next = curr.next;
            curr.next= prev;
            prev= curr;
            curr = Next;
        }
        head = prev;
    }

    public static void main(String[] args) {
        //manual way to create linkedList and manual way tp create operations...

        // LinkedLL list = new LinkedLL();
        // list.addFirst(3);
        // list.addFirst(2);
        // list.addFirst(1);
        // list.addLast(4);
        // list.print();
        // list.reverseLL();
        // list.print();


        //Automatic way to crate linkedList and app inbuild operations...
        LinkedList <Integer> ll = new LinkedList<>();
        ll.addFirst(2);
        ll.addLast(4);
        ll.addFirst(1);
        System.out.println(ll);
        System.out.println(ll.get(2));
        Collections.reverse(ll);
        System.out.println(ll);
        System.out.println(ll.size());
        System.out.println(ll.get(2));
    }
}
