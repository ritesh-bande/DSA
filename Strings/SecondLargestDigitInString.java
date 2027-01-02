class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        
        int max= Integer.MIN_VALUE;
        int secmax=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
             if (ch >= '0' && ch <= '9') {
                int num = ch - '0';
                if (num > max) {
                    max = num;
                }
                
            }
        
        }
          for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int num = ch - '0';
                if (num > secmax && num!=max) {
                    secmax=num;
                }
            }
        
        }


        return secmax;
        
    }
}
