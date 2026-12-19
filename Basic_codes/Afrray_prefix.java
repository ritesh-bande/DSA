class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int n = s.length();

        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                // If s ends in the middle of a word, or characters don't match
                if (idx == n || s.charAt(idx) != word.charAt(i)) {
                    return false;
                }
                idx++;
            }
            // Exact match completed at a full word boundary
            if (idx == n) {
                return true;
            }
        }

        // All words used, but s still has remaining characters
        return false;
    }
}
