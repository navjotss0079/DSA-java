public class swapknode{
    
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
    public void swap(int k){
        Node slow=head;
        Node fast=head;
        Node first=head;
        for(int i=0;i<k;i++){
            fast=fast.next;
            if(i<k-1) first=first.next;
        }
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        int temp=first.data;
        first.data=slow.data;
        slow.data=temp;
    }

    public static void main(String[] args) {
        swapknode ll = new swapknode();

        ll.insertLast(5);
        ll.insertLast(10);
        ll.insertLast(15);
        ll.insertLast(20);
        ll.insertLast(25);
        ll.insertLast(30);
        ll.insertLast(35);
        ll.insertLast(40);
        ll.display();
        int k=3;
        ll.swap(k);

        ll.display();
    }
}