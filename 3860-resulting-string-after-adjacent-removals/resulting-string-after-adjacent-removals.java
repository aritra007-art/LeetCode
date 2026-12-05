class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            int len = sb.length();
            if (len > 0 && isConsecutive(sb.charAt(len - 1), c)) {
                sb.deleteCharAt(len - 1); // Pop the matching character
            } else {
                sb.append(c); // Push current character
            }
        }
        
        return sb.toString();
    }
    
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        // Diff is 1 for standard neighbors (e.g., 'a' & 'b')
        // Diff is 25 for circular wrap-around ('a' & 'z')
        return diff == 1 || diff == 25;
    }
}
