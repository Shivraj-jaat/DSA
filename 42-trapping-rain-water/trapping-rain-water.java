class Solution {
    public int[] leftMax(int[] height){
        int n = height.length;
        int[] ans = new int[n];

       ans[0] = height[0];
        
        for(int i=1; i<n; i++){
             ans[i] = Math.max(ans[i-1], height[i]);
        }
        return ans;
    }

     public int[] rightMax(int[] height){
        int n = height.length;
        int[] ans = new int[n];

        ans[n-1] = height[n-1];
        
        for(int i=n-2; i>=0; i--){
             ans[i] = Math.max(ans[i+1], height[i]);
        }
        return ans;
    }
    public int trap(int[] height) {
        int n = height.length;
        int sum = 0;

        int[] leftMax = leftMax(height);
        int[] rightMax = rightMax(height);


        for(int i=0; i<n; i++){
            int width = 1;
            int h = Math.min(leftMax[i], rightMax[i]) - height[i];

            sum += (h * width);
        }
        return sum;
    }
}