class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        
        // 1. Initialize each index as its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        
        // 2. Union connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        
        // 3. Group characters by their root parent into a min-heap
        Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();
        char[] chars = s.toCharArray();
        
        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(chars[i]);
        }
        
        // 4. Reconstruct the string using the smallest available character per group
        for (int i = 0; i < n; i++) {
            int root = find(i);
            chars[i] = groups.get(root).poll();
        }
        
        return new String(chars);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }
}
