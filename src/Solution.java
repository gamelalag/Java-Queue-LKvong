void main(String[] args) {
    CircularQueue c = new CircularQueue();
    c.enqueue(10);
    c.enqueue(20);
    c.enqueue(30);
    c.enqueue(40);
   c.display();
   c.dequeue();
    c.display();
}