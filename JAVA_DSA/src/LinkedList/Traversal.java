package LinkedList;


public class Traversal {
    public static class node {
        int data;
        node next;
        public node(int data) {
            this.data = data;
            this.next = null;
        }
    }public static node head;
    public static node tail;
    public static void insertatend(int value) {
        node temp = new node(value);
        if (head == null) {
            head = temp;
            tail = temp;
        } else {
            tail.next = temp;
            tail = temp;
        }
    }
    public static void display() {
        node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }System.out.println("null");
    } public static void findmin(){
        node slow = head;
        node fast = head;
        while(fast != null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;} if(slow != null){
            System.out.println("middle element" +slow.data);
        } else {
            System.out.println("linked list is empty");
        }
    }
    public static void main(String[] args) {
        insertatend(10);
        insertatend(20);
        insertatend(30);
        insertatend(40);
        insertatend(50);

        display();
    findmin();}
}
