class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];

        for(int i = 1; i < n; i++){
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        long minDiff = Integer.MAX_VALUE;
        int resultIdx = 0;      
        for(int i = 0; i < n; i++){
            long first = prefixSum[i] / (i + 1);
            long last = 0;
            if(n - i - 1 > 0){
                last = (prefixSum[n - 1] - prefixSum[i]) / (n - i - 1);
            }
            long diff = Math.abs(first - last); 
            if(diff < minDiff){
                minDiff = diff;
                resultIdx = i;
            }
        }
        
        return resultIdx;
    }
}