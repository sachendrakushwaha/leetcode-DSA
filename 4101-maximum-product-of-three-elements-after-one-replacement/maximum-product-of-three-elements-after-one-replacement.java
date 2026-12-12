class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        long MAX_VAL = 100000L;
        long MIN_VAL = -100000L;

        long opt1 = MAX_VAL * nums[n - 1] * nums[n - 2];
        
        
        long opt2 = MAX_VAL * nums[0] * nums[1];
        
        long opt3 = MIN_VAL * nums[0] * nums[n - 1];
        
        
        long orig1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
        long orig2 = (long) nums[0] * nums[1] * nums[n - 1];
        
        return Math.max(
            Math.max(opt1, Math.max(opt2, opt3)),
            Math.max(orig1, orig2)
        );




    }
}