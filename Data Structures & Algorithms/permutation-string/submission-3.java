class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int s1_len = s1.length();
        int s2_len = s2.length();

        if (s1_len > s2_len) {
            return false;
        }

        int[] s1_freq = new int[26];
        int[] win_freq = new int[26];

        for (int i = 0; i < s1_len; i++) {
            s1_freq[s1.charAt(i) - 'a']++;
            win_freq[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(s1_freq, win_freq)) {
            return true;
        }

        int left = 0;
        for (int right = s1_len; right < s2_len; right++) {
            win_freq[s2.charAt(left)-'a']--;
            left++;
            win_freq[s2.charAt(right) - 'a']++;
            if (Arrays.equals(s1_freq, win_freq)) {
                return true;
            }
        }
        return false;
    }
}
