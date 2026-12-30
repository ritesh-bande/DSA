
class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0)return 0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int maxlen=1;
        for(int num:set){
            if(!set.contains(num-1)){
                int currnum=num;
                int len=1;
                while(set.contains(currnum+1)){
                    len++;
                    currnum++;

                }
                maxlen=Math.max(len,maxlen);
            }
        }
        return maxlen;

        
    }
}
