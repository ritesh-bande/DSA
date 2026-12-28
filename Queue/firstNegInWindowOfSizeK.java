class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        List<Integer> list=new ArrayList<>();
        Queue<Integer> q=new LinkedList<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]<0){
                q.add(i);
            }
        }
        for(int i=0;i<=n-k;i++){
            while(q.size()>0 && i>q.peek()){
                q.remove();
            }
            if(q.size()>0 && q.peek()<=i+k-1){
                list.add(arr[q.peek()]);
            }
            else{
                list.add(0);
            }
        }
        return list;
        
    }
}
