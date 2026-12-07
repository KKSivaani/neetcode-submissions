
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        // Max Heap storing indices
        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(nums[b], nums[a]));

        int idx = 0;

        for (int right = 0; right < n; right++) {
            // 1. Add current index
            pq.offer(right);

            // 2. Calculate left boundary
            int left = right - k + 1;

            // 3. Remove expired indices
            while (!pq.isEmpty() && pq.peek() < left) {
                pq.poll();
            }

            // 4. Store maximum once window is complete
            if (right >= k - 1) {
                ans[idx++] = nums[pq.peek()];
            }
        }

        return ans;
    }
}
