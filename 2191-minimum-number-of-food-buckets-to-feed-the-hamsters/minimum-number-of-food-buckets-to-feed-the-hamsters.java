class Solution {
    public int minimumBuckets(String hamster) {
        int n = hamster.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamster.charAt(i) == 'H') {
                // 1. Greedy choice: Place bucket to the right (i + 1) if possible.
                // This can potentially feed another hamster at i + 2.
                if (i + 1 < n && hamster.charAt(i + 1) == '.') {
                    buckets++;
                    // Skip i + 1 (the bucket) and i + 2 (already fed by this bucket)
                    i += 2; 
                } 
                // 2. Fallback: Place bucket to the left (i - 1) if right isn't available.
                else if (i - 1 >= 0 && hamster.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Impossible: No adjacent empty space on either side.
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
