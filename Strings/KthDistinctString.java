class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> f=new HashMap<>();
        for(String str:arr){
            f.put(str,f.getOrDefault(str,0)+1);

        }
        for(String str:arr){
            if(f.get(str)==1){
                k--;
            }
            if(k==0){
                return str;
            }
        }
        return "";
      
    }
}
