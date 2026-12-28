class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        // code here
        Queue<Integer> st=new LinkedList<>();
        int n=q.size();
        for(int i=1;i<=n/2;i++){
            st.add(q.remove());
        }
        while(st.size()!=0){
            q.add(st.remove());
            q.add(q.remove());
        }
        
    }
}
