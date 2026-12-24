class Solution {
    public int countKDifference(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int count=0;
        for(int ele:nums){
            if(!map.containsKey(ele))map.put(ele,1);
            else{
                map.put(ele,map.get(ele)+1);
            }
        }
        for(int ele:map.keySet()){
            int rem1=ele-k;
            int rem2=ele+k;
            if(map.containsKey(rem1))count+=(map.get(rem1))*(map.get(ele));
            if(map.containsKey(rem2))count+=(map.get(rem2))*(map.get(ele));
        }
        count/=2;

        return count;
        
    }
}
