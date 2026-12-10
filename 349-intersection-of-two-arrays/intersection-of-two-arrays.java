class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<nums1.length; i++){
            set.add(nums1[i]);
        }

        HashSet<Integer> set1 = new HashSet<>();

        for(int i=0; i<nums2.length; i++){
            if(set.contains(nums2[i])){
                set1.add(nums2[i]);
            }
        }

        int[] ans = new int[set1.size()];
        int idx = 0;

       for(int it : set1){
            ans[idx] = it;
            idx++;
       }
        return ans;
    }
}