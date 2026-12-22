class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        
        // Count occurrences of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // Sort frequencies in ascending order
        Arrays.sort(freq);
        
        // Sum the smallest (26 - k) frequencies so at most k distinct remain
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }
        
        return deletions;
    }
}
