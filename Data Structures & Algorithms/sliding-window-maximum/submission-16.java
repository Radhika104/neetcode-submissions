class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
     //using maxHeap

     PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b)->b[0]-a[0]);
     int[] output=new int[nums.length-k+1];
     int index=0;

     for(int i=0;i<nums.length;i++)
     {
          maxHeap.add(new int[]{nums[i],i});
          if(i>=k-1)
          {
              //condition to pull out if max is not in current window
              while(maxHeap.peek()[1]<i-k+1)
              {
                maxHeap.poll();
              }

              //otherwise add to output
              output[index++]=maxHeap.peek()[0];
          }
     }

     return output;
      
    }

    public static int findMax(int[] nums,int i,int j)
    {
        int max=Integer.MIN_VALUE;
        for(int c=i;c<=j;c++)
        {
            max=Math.max(max,nums[c]);
        }
        return max;
    }
}
