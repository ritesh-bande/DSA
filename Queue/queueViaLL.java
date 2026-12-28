/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
}*/

class myQueue {
    private Node f;
    private Node r;
    private int count;
    public myQueue() {
        // Initialize your data members
        f=null;
        r=null;
        count=0;
        
    }

    public boolean isEmpty() {
        // check if the queue is empty
        if(f==null)return true;
        return false;
    }

    public void enqueue(int x) {
        // Adds an element x at the rear of the queue.
        Node temp=new Node(x);
        if(r==null){
            r=f=temp;
            
        }
        else{
            r.next=temp;
            r=temp;
        }
        count++;
        
    }

    public void dequeue() {
        if (isEmpty()) {
                  return;
              }
        // Removes the front element of the queue
        f=f.next;
        if (f == null) {
                  r = null;
              }
        count--;
    }

    public int getFront() {
        // Returns the front element of the queue.
        // If queue is empty, return -1.
        if(f==null)return -1;
        return f.data;
        
    }

    public int size() {
        // Returns the current size of the queue.
        return count;
    }
}
