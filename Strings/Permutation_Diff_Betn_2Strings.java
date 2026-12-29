class Solution {
    public long findPermutationDifference(String s, String t) {
        long totalDiff=0;
        int[] diff=new int[26];
        for(int k=0;k<s.length();k++){
            diff[s.charAt(k)-'a']++;
            diff[t.charAt(k)-'a']--;
            for(int c=0;c<26;c++){
                totalDiff+=Math.abs(diff[c]);
            }
        }
        return totalDiff;
        
    }
}
