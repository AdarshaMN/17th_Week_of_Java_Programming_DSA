//Queue using linked list
//Insertion: Rear
//Deletion: front
//FIFO(First In First Out)
//Time Complexity:
//enqueue : O(1)
//Dequeue : O(1)
//Peek : O(1)
//Display : O(n)
//Isempty : O(1)
//Space Complexity: One nodes uses O(1) space  thereFore Total Space used is O(n)

public class QueueUsingLL {
    
    //Initially queue has no nodes
    //Hence,
    Node front;
    Node rear;

    QueueUsingLL()
    {
        front = null;
        rear = null;

    }

    public boolean isEmpty()
    {
        return rear == front;
    }

    public void enqueue(int value)
    {
        Node newNodeQueue = new Node(value);

        //Step 2): check if Queue is empty
        if(isEmpty())
        {
            front = newNodeQueue;
            rear = newNodeQueue;
        }

        //Step 3) Queue is already have Nodes
        else
        {
            rear.next = newNodeQueue;
            rear = newNodeQueue;
        }

        System.out.println(value + " Inserted");
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }
        //step 2: stored delete value
        int value = front.data;

        //step 3: move front
        front = front.next;

        //step 4: if queue is empty, rear also should become null
        if(front == null)
        {
            rear = null;
        }

        return value;
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Peek is empty");
            return -1;
        }

        return front.data;
    }

    public void dispaly()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        Node temp = front;

        while(temp != null)
        {
            System.out.println(temp.data);

            if(temp.next != null)
            {
                System.out.println("-->");
            }

            temp = temp.next;
        }

        System.out.println("<--Rear");
    }
}
