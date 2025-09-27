public class LL {

    class Node{
        int Data;
        Node next;

        public Node(int Data){
            this.Data = Data;
            this.next = next;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int Data){
        Node newNode = new Node(Data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public void addLast(int Data){
        Node newNode = new Node(Data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void addMiddle(int idx , int Data){
        //addFirst:
        if (idx == 0) {
            // Node newNode = new Node(Data);
            // size++;

            // if (head == null) {
            //     head = tail = newNode;
            //     return;
            // }
            // newNode.next = head;
            // head = newNode;
            addFirst(Data);
            return;
        }
        Node newNode = new Node(Data);
        Node temp = head;
        int i=0;

        while (i < idx-1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void print(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.Data + "-->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static boolean isCycle(){
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null){
            slow = slow.next; //1
            fast = fast.next.next;//2 steps

            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        LL ll = new LL();
        // ll.addFirst(4);
        // ll.addFirst(3);
        // ll.addFirst(2);
        // ll.addFirst(1);
        // ll.addLast(5);
        // // ll.addMiddle(4, 33);
        // ll.print();
        // System.out.println(ll.size);
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head;
        System.out.println(isCycle());

    }
}
