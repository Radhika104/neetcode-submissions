class Solution {
    public int maxArea(int[] heights) {
        
        int i=0;
        int j=heights.length-1;
        int maxWater=0;
        while(i<j)
        {
            int currentAmount = Math.min(heights[j],heights[i])*(j-i);
            maxWater = Math.max(currentAmount,maxWater);

            if(heights[i]<=heights[j]) i++;
            else j--;
        }

        return maxWater;


    }
}
