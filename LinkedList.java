public class LinkedList {

    public static class Node {
        int Data;
        Node next;

        public Node(int Data){
            this.Data= Data;
            this.next=next;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int Data){
        Node newNode = new Node(Data);
        size++;
        if (head == null) {
            head=tail=newNode;
            return;
        }

        newNode.next=head;
        head = newNode;
    }

    public static int removeFirst(){
        int value = head.Data;
        head = head.next;
        return value;
    }
    public void addLast(int Data){
        Node newNode = new Node(Data);
        size++;
        if (tail == null) {
            head=tail=newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    public static int removeLast(){
        if (size == 0) {
            System.out.println("LinkedList is empty..");
        }else if(size == 1){
            int value= head.Data;
            head=tail=null;
            size --;
            return value;
        }

        Node prev = head;
        for(int i=0; i<size-2; i++){
            prev= prev.next;
        }
        int value = prev.next.Data;
        prev.next=null;
        tail = prev;
        size--;
        return value;

    }

    public void addMiddle(int idx, int Data){
        if (idx == 0) {
           //addFirst Logic
            Node newNode = new Node(Data);
            size++;
            if (head == null) {
                head=tail=newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
            return;
        }

        Node newNode = new Node(Data);
        size++;
        Node temp = head;
        int i=0;

        while (i< idx-1) {
            temp = temp.next;
            i++;
        }
        newNode.next= temp.next;
        temp.next = newNode;
    }

    public void print(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.Data+"-->");
            temp = temp.next;
        }
        // System.out.print("null");
    }

    public static int itrSearch(int Key){
        Node temp = head;
        int i=0;
        
        while(temp != null){
            if (temp.Data == Key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    public int helper(Node head, int key){
        if(head == null){
            return -1;
        }
        if (head.Data == key) {
            return 0;
        }

        int idx = helper(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx +1;
    }

    public int recSearch(int key){
        return (helper(head, key));
    }

    public void revLinkedList(){
        Node curr = tail = head;
        Node next;
        Node prev = null;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void deleteNthfromEnd(int n){
        int size =0;
        Node temp = head;

        while (temp != null) {
            temp = temp.next;
            size++;
        }

        if (size == n) {
            head = head.next; //remove First
            return;
        }

        int i =1;
        int iToFind = size-n;
        Node prev = head;
        while (i< iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return;
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        // ll.addMiddle(0, 5);
        ll.print();
        System.out.println();
        // ll.removeFirst();
        // ll.removeLast();
        // ll.print();
        // System.out.println();

        // System.out.println(ll.itrSearch(33));
        // System.out.println(ll.recSearch(33));
        ll.revLinkedList();
        // ll.deleteNthfromEnd(3);
        ll.print();



        // System.out.println(ll.size);
        // System.out.println();
        // System.out.println(head.next.Data);

    }
}
