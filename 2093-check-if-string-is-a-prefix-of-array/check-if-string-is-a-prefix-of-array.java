class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                // Return false if s ends mid-word or characters mismatch
                if (i == n || s.charAt(i) != word.charAt(j)) {
                    return false;
                }
                i++;
            }
            // Exact match achieved at the end of a full word
            if (i == n) {
                return true;
            }
        }

        return false;
    }
}
