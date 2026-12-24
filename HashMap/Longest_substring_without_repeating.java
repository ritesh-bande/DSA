class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        HashSet<Character> set=new HashSet<>();
        int i=0,j=0,maxlen=1;
        while(j<s.length()){
            char ch=s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }
            else{
                int len=j-i;
                maxlen=Math.max(maxlen,len);
                while(s.charAt(i)!=s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                    
                }
                i++;
                j++;
            }
        }
        int len=j-i;
        maxlen=Math.max(len,maxlen);
        return maxlen;
  
    }
}
