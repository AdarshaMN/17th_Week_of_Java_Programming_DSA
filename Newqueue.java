public class Newqueue {
    
    public static void main(String[] args) {
        
        QueueUsingArrayList q = new QueueUsingArrayList();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);

        q.display();

        System.out.println("Front: " + q.front());
        System.out.println("Rear: " + q.rear());

        System.out.println("Removed: " + q.dequeue());

        q.display();
    }
}
