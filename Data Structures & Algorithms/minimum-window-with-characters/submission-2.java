
class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length() || t.isEmpty()) {
            return "";
        }

        int[] tFreq = new int[128];

        for (char ch : t.toCharArray()) {
            tFreq[ch]++;
        }

        int[] winFreq = new int[128];

        int left = 0;
        int formed = 0;
        int required = t.length();

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            winFreq[ch]++;

            // Check whether this character
            // satisfies a required occurrence
            if (tFreq[ch] > 0 &&
                winFreq[ch] <= tFreq[ch]) {
                formed++;
            }

            // All required characters are matched
            while (formed == required) {

                int windowLen = right - left + 1;

                if (windowLen < minLen) {
                    minLen = windowLen;
                    start = left;
                }

                char leftChar = s.charAt(left);

                winFreq[leftChar]--;

                // Removing this character makes
                // the window invalid
                if (tFreq[leftChar] > 0 &&
                    winFreq[leftChar] < tFreq[leftChar]) {
                    formed--;
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
            ? ""
            : s.substring(start, start + minLen);
    }
}
