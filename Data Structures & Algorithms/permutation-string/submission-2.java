class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int s1Len = s1.length();
        int s2Len = s2.length();

        if (s1Len > s2Len) {
            return false;
        }

        int[] s1Freq = new int[26];

        for (char ch : s1.toCharArray()) {
            s1Freq[ch - 'a']++;
        }

        // window size = s1Len
        int left = 0;
        int right = 0;

        int[] winFreq = new int[26];
        while (right < s2Len) {
            winFreq[s2.charAt(right) - 'a']++;
            // shrink
            while (right - left + 1 > s1Len) {
                winFreq[s2.charAt(left) - 'a']--;
                left++;
            }

            if (Arrays.equals(s1Freq, winFreq)) {
                return true;
            }

            right++;
        }
        return false;
    }
}
