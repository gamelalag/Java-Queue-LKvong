import java.util.NoSuchElementException;

public class CircularQueue {
    private Node rear = null;
    public boolean isEmpty() {
        return rear == null;
    }
    public void enqueue(int data) {
        Node newNode = new Node(data);
        if(rear == null) {
            rear = newNode;
            rear.next = rear;
        }else{
            newNode.next = rear.next;
            rear.next = newNode;
            rear = newNode;
        }
    }
    public int dequeue() {
        if(isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        Node front = rear.next;
        int value = front.data;
        if(rear == front) {
            rear = null;
        }else{
            rear.next = front.next;
        }
        return value;
    }
    public void display() {
        if(isEmpty()) {
            System.out.println("Queue is empty");

        }
        Node temp = rear.next;
        do{
            System.out.print(temp.data + " ");
            temp = temp.next;
        }while(temp != rear.next);
        System.out.println();
    }
}
