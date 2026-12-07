public class Driver {
    
    public static void main(String[] args) {
        
        DEQueueArray dq = new DEQueueArray(4);

        System.out.println("Insert At Rear");
        dq.insertFromRear(10);
        dq.insertFromRear(20);
        dq.insertFromRear(30);

        System.err.println();

        System.out.println("Insert Ar Front");
        dq.insertFromFront(5);
        dq.insertFromFront(2);

        System.out.println();
        dq.display();

        System.out.println();

        System.out.println("Delete Front " + dq.deleteFromFront());
        dq.display();

        System.out.println();
        System.out.println("Insert Rear");
        dq.insertFromRear(40);
        dq.display();

        System.out.println();

        System.out.println("Insert Front");
        dq.insertFromFront(1);
        dq.display();
    }
}
