class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        
        for(int i = 0; i < n; i++){
            nums[i] = Math.abs(nums[i]);
        }

        long largest = Long.MIN_VALUE;
        long slargest = largest;

        for(int i = 0; i < n; i++){
            if(nums[i] > largest){
                slargest = largest;
                largest = nums[i];
            }
            else if(nums[i] > slargest){
                slargest = nums[i];
            }
        }
        return (largest * slargest * 100000L);
    }
}