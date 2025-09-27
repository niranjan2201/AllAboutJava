
import java.util.LinkedList;
public class AL {

    static class Node{
        int Data;
        Node next;

        Node(int Data) {
            this.Data = Data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public void reverseLL(){
        Node prev = null;
        Node curr = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next= prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
    public void print(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.Data + "->");
            temp = temp.next;
        }
        System.out.print("null");
    }
    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

     public static void main(String[] args) {
       AL list = new AL();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.print();
        System.out.println();
        list.reverseLL();
        list.print();
        
     }
}