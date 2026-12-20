class Solution {
    public long subArrayRanges(int[] nums) {
        long maxSum = sumOfSubarrayMaximums(nums);
        
        // Negate all elements so finding maximums yields the negated minimums
        for (int i = 0; i < nums.length; i++) {
            nums[i] = -nums[i];
        }
        
        long negatedMinSum = sumOfSubarrayMaximums(nums);
        return maxSum + negatedMinSum;
    }

    private long sumOfSubarrayMaximums(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);

        Deque<Integer> stack = new ArrayDeque<>();

        // Find index of the previous strictly greater element
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                left[i] = stack.peek();
            }
            stack.push(i);
        }

        stack.clear();

        // Find index of the next greater or equal element (prevents duplicate counting)
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                right[i] = stack.peek();
            }
            stack.push(i);
        }

        long total = 0;
        for (int i = 0; i < n; i++) {
            // Number of subarrays where nums[i] is the maximum
            long count = (long) (i - left[i]) * (right[i] - i);
            total += count * nums[i];
        }

        return total;
    }
}
