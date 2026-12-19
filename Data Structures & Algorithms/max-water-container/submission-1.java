class Solution {
    public int maxArea(int[] nums) {
        int len = nums.length;
        int l = 0, r = len - 1,max = 0;
        int ans = 0;
        while(l < r){
            max = Math.max(Math.min(nums[l],nums[r]) * (r-l), max);
            System.out.println(max);
            if(nums[l] < nums[r]) l++;
            // else if(nums[l] == nums[r]){
            //     l++; r--;
            // }
            else r--;
           
        }
        return max;

    }
}


/*





*/
