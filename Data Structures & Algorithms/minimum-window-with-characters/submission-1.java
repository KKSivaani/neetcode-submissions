class Solution {
    private boolean compare(int[] tFreq, int[] sFreq) {
        for (int i = 0; i < 128; i++) {
            if (tFreq[i] > 0 && sFreq[i] < tFreq[i]) {
                return false;
            }
        }
        return true;
    }
    public String minWindow(String s, String t) {
        // as both A.. a.. can exist
        int[] tFreq = new int[128];
        for (char ch : t.toCharArray()) {
            tFreq[ch]++;
        }

        int left = 0;
        int right = 0;
        String ans = "";

        int[] winFreq = new int[128];
        while (right < s.length()) {
            char rch = s.charAt(right);
            if (tFreq[rch] >= 1) {
                winFreq[s.charAt(right)]++;
            }
            // boolean wasEqual = compare(tFreq, winFreq);
            while (compare(tFreq, winFreq)) {
                String str = s.substring(left, right + 1);
                if (ans == "") {
                    ans = str;
                } else if (ans.length() > str.length()) {
                    ans = str;
                }

                if (winFreq[s.charAt(left)] > 0) {
                    winFreq[s.charAt(left)]--;
                }
                left++;
            }
            // if (wasEqual) {
            //     left--;
            //     String str = s.substring(left,right+1);
            //     if (ans == "") {
            //         ans = str;
            //     } else if (ans.length() > str.length()) {
            //         ans = str;
            //     }
            // }
            right++;
        }
        return ans;
    }
}
