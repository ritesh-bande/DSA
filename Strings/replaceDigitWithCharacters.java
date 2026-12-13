class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        
        // Iterate only over odd indices where digits are located
        for (int i = 1; i < arr.length; i += 2) {
            // Convert digit char to integer value (arr[i] - '0') 
            // and add it to the previous character's ASCII value
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        
        return new String(arr);
    }
}
