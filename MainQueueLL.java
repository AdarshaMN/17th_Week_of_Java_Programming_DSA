public class MainQueueLL {
    
    public static void main(String[] args) {
        
        QueueUsingLL ql = new QueueUsingLL();

        System.out.println("--------");
        System.err.println("Initially");
        System.out.println("--------");

        ql.dispaly();

        System.out.println();

        System.out.println("Is Empty " + ql.isEmpty());

        System.out.println("\n--------");
        System.out.println("Enqueue");
        System.err.println("--------");

        ql.enqueue(10);
        ql.enqueue(20);
        ql.enqueue(40);
        ql.enqueue(30);
        ql.enqueue(50);

        ql.dispaly();

        System.out.println();

        System.out.println("\n--------");
        System.out.println("Dequeue");
        System.out.println("--------");

        ql.dispaly();
        System.out.println();

        System.out.println("Dequeue " + ql.dequeue());
        System.out.println("Dequeue " + ql.dequeue());
        System.out.println("Dequeue " + ql.dequeue());
        System.out.println("Dequeue " + ql.dequeue());
        System.out.println("Dequeue " + ql.dequeue());

        ql.dispaly();

        System.out.println();

        System.out.println("is Empty " + ql.isEmpty());

        System.err.println();

        System.out.println("Try on more dequeue");

        
    }
}
