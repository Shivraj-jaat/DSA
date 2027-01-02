class Solution {
    public void solve(int[] nums, int idx, List<List<Integer>> ans, List<Integer> curr){
        if(idx == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        solve(nums, idx+1, ans, curr);
        curr.add(nums[idx]);
        solve(nums, idx+1, ans, curr);
        curr.remove(curr.size()-1);

      

    }
    public List<List<Integer>> subsets(int[] nums) {
         List<List<Integer>> ans = new ArrayList<>();
         List<Integer> curr = new ArrayList<>();
         solve(nums, 0, ans, curr);
         return ans;
    }
}