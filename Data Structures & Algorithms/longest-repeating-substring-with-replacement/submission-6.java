class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int right = 0;
        int maxLen = 0;
        int maxFreq = 0;
        while (right < s.length()) {
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);

            // replacement = window - maxFreq
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left)-'A']--;
                left++;
                maxFreq = 0;
                for (int f : freq) {
                    maxFreq = Math.max(maxFreq, f);
                }
            }

            maxLen = Math.max(right - left + 1, maxLen);
            right++;
        }
        return maxLen;
    }
}
