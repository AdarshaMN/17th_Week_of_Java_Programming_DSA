import java.util.*;

public class QueueUsingArrayList {
    
    ArrayList<Integer> queue = new ArrayList<>();

    public boolean isEmpty()
    {
        return queue.isEmpty();
    }

    public void enqueue(int value)
    {
        queue.add(value);
        System.out.println(value);
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        int result = queue.remove(1);
        return result;
    }

    public int front()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
        }

        return queue.get(0);
    }

    public int rear()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
        }

        return queue.get(queue.size() - 1);
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Queue Elements are: ");
        
        for(int i = 0; i < queue.size(); i++)
        {
            System.out.println(queue.get(i));
        }
    }
}
