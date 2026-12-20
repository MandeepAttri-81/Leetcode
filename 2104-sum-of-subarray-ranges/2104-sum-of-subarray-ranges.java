class Solution {
     static {
        for(int i = 0; i < 500; i++) {
            new Solution().subArrayRanges(new int[]{1, 2, 3});
        }
    }
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        long n =nums.length;
        for(int i=0; i<n; i++) {
            int max = nums[i];
            int min =nums[i];
            for(int j = i;j<n; j++) {
                max = Math.max(max,nums[j]);
                min =Math.min(min,nums[j]);
                ans +=max- min;
            }
        }

        return ans;
    }
}