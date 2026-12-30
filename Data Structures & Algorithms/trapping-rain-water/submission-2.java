class Solution {
    public int trap(int[] height) {
        
        int maxleft = height[0];
        int maxright = height[height.length-1];
        int i=1;
        int j=height.length-2;
        int ans=0;
        while(i<=j)
        {
           if (maxleft <= maxright) {
                maxleft = Math.max(maxleft, height[i]);
                ans += maxleft - height[i];
                i++;
            } else {
                maxright = Math.max(maxright, height[j]);
                ans += maxright - height[j];
                j--;
            }

        }

      return ans;

    }
}
