class MyQueue {
    Stack<Integer> st=new Stack<>();
    Stack<Integer> sst=new Stack<>();

    public MyQueue() {
        
    }
    
    public void push(int x) {
        st.push(x);
        
    }
    
    public int pop() {
        while(st.size()>1){
            sst.push(st.pop());
        }
        int front=st.pop();
        while(sst.size()>0){
            st.push(sst.pop());
        }
        return front;
        
    }
    
    public int peek() {
          while(st.size()>1){
            sst.push(st.pop());
        }
        int front=st.peek();
        while(sst.size()>0){
            st.push(sst.pop());
        }
        return front;
        
    }
    
    public boolean empty() {
        return (st.size()==0);
        
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */
