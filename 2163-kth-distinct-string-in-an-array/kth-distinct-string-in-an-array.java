class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> count = new HashMap<>();
        
        // First pass: count occurrences of each string
        for (String str : arr) {
            count.put(str, count.getOrDefault(str, 0) + 1);
        }
        
        // Second pass: iterate through the original array to preserve order
        for (String str : arr) {
            if (count.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }
        
        return "";
    }
}
