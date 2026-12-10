class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[n];

        for(int i = 0; i < n; i++){
            map.put(nums[i], i);
            result[i] = nums[i];
        }
        for(int i = 0; i < operations.length; i++){
            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            int idx = map.get(oldVal);
            result[idx] = newVal;
            map.put(newVal, idx);
        }
        return result;
    }
}