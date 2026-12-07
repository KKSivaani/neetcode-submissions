class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int maxCap = 0;
        int sum = 0;

        for(int w: weights){
            maxCap = Math.max(maxCap, w);
            sum += w;
        }

        int start = maxCap;
        int end = sum;
        int ans = sum;

        while(start <= end){
            int mid = start + (end-start)/2;

            int d = 1;
            int load = 0;

            for(int i = 0; i < weights.length; i++){
                if(load + weights[i] > mid){
                    d++;
                    load = weights[i];
                }else{
                    load += weights[i];
                }
            }

            if(d <= days){
                ans = mid;
                end = mid-1;
            }else{
                start = mid+1;
            }
        }

        return ans;
    }
}