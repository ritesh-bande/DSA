class Solution {
    public int calPoints(String[] arr) {
        Stack<String> st=new Stack<>();
        for(int i=0;i<arr.length;i++){
            String s=arr[i];
            if(s.equals("C")){
                st.pop();
            }
            else if(s.equals("D")){
                st.push(2*(st.peek()));
            }
            else if(s.equals("+")){
                int top=st.pop();
                int stop=st.peek();
                int sum=top+stop;
                st.push(top);
                st.push(sum);
            }
            else{
                st.push(Integer.parseInt(s));
            }
        }
        int maxsum=0;
        while(st.size()>0){
            maxsum+=st.pop();
        }
        return maxsum;
        
    }
}
