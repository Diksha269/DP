class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        Set<List<Integer>> res = new HashSet<>();
        int t=0;
        while(t < n){
            int l = t+1, r=n-1;
            while(l < r){
                List<Integer> ans = new ArrayList<>();
                if(nums[l] + nums[r] == -nums[t]){
                    ans.add(nums[t]);
                    ans.add(nums[l]);
                    ans.add(nums[r]);
                    res.add(ans);
                    l++;
                    r--;
                }
                else if(nums[l] + nums[r] > -nums[t]) r--;
                else l++;
            }
            t++;
        }
        List<List<Integer>> result = new ArrayList<>();
        for(List<Integer> l : res){
            result.add(new ArrayList(l));
        }
        return result;

    }
}


/*



3,0,-2,-1,1,2

-2 -1 0 1 2 3



x+y+z = 0
-x = y+z



*/
