public class lec1 {

    class Node {
        int data;
        Node next;

        Node(int val) {
            this.data = val;
            this.next = null;
        }
    }

    Node head;
    Node tail;
    int size;

    public void insertFirst(int val) {
        Node newnode = new Node(val);

        newnode.next = head;
        head = newnode;

        if (tail == null) {
            tail = head;
        }

        size++;
    }

    public void insertLast(int val) {
        Node newnode = new Node(val);

        if (tail == null) {
            head = tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }

        size++;
    }

    public void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("END");
    }
    public void insertAtKth(int val,int k){
        if(k>size){
            System.out.println("Not Possible");
            return;
        }
        Node temp=head;
        for(int i=1;i<k;i++){
            temp=temp.next;
        }
        Node nn=new Node(val);
        temp.next=nn;
        nn.next=temp.next.next;

    }

    public static void main(String[] args) {
        lec1 ll = new lec1();

        ll.insertFirst(10);
        ll.insertFirst(20);
        ll.insertLast(5);

        ll.display();
    }
}