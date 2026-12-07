class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int minSize = Integer.MAX_VALUE;
        int sum = 0;

        for (int right = 0; right < nums.length; right++) {
            sum = sum + nums[right];
            while (sum >= target) {
                minSize = Math.min(right - left + 1, minSize);
                sum = sum - nums[left];
                left++;
            }
        }

        return minSize == Integer.MAX_VALUE ? 0 : minSize;
    }
}