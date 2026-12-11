import java.util.*;

public class StackUsingArrayList {
    
    ArrayList<Integer> stack = new ArrayList<>();

    private int size = 0;

    public StackUsingArrayList(int value)
    {
        this.size = value;
    }
    
    public void push(Integer data)
    {
        if(stack.size() == this.size)
        {
            System.out.println("Stack is Full");
            return;
        }

        stack.addLast(data);
    }

    public Integer pop()
    {
        if(stack.size() > 0)
        {
            return stack.removeLast();
        }
        else
        {
            return -100;
        }
    }

    public Integer peek()
    {
        if(stack.size() > 0)
        {
            return stack.getLast();
        }
        else
        {
            return -100;
        }
    }

    public boolean isEmpty()
    {
        if(stack.size() == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public boolean isFull()
    {
        if(stack.size() == this.size)
        {
            return true;
        }
        else{
            return false;
        }
    }
}
