/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findPeak(MountainArray mountainArr, int n) {
        int start = 0;
        int end = n - 1;
        int peak = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < n - 1 && mountainArr.get(mid) > mountainArr.get(mid + 1)) {
                peak = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return peak;
    }
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        if (n < 3) {
            return -1;
        }
        int peak = findPeak(mountainArr, n);
        int peakEle = mountainArr.get(peak);
        if (peakEle == target) {
            return peak;
        }
        // left search
        int left = 0;
        int right = peak;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midEle = mountainArr.get(mid);
            if (midEle == target) {
                return mid;
            } else if (midEle < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        // right search
        left = peak;
        right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midEle = mountainArr.get(mid);
            if (midEle == target) {
                return mid;
            } else if (midEle > target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}