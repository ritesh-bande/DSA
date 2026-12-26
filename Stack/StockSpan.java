class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        // code here
        int n=arr.length;
        ArrayList<Integer> ans=new ArrayList<>();
        int[] stock=new int[n];
        stock[0]=1;
        
        Stack<Integer> st=new Stack<>();
        st.push(0);
        for(int i=1;i<n;i++){
            while(st.size()>0 && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            if(st.size()==0){
                stock[i]=i+1;
            }
            else{
                stock[i]=i-st.peek();
            }
            st.push(i);
        }
        for(int i=0;i<n;i++){
            ans.add(stock[i]);
        }
        return ans;
    }
}
