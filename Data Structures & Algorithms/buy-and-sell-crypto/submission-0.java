class Solution {
    public int maxProfit(int[] nums) {
        int n = nums.length, ans = 0;
        int min = nums[0];
        for(int i=1; i<n; i++){
            ans = Math.max(ans, nums[i] - min);
            min = Math.min(min,nums[i]);
        }
        return ans;
    }
}
