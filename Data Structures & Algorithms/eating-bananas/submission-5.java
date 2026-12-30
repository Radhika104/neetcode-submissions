class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        //find the max element
        int max = Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++) max=Math.max(max,piles[i]);


        //applying binnary search from 1->max element of the array to calculte the total hours
        int low=1;
        int high=max;
        while(low<=high)
        {
            int mid = low+(high-low)/2;
            int totalHours = calcuateTotalHours(piles,mid);

            if(totalHours<=h)
            {
                 high=mid-1;
            }
            else
            {
                 low=mid+1;  
            }
        }
        return low;

    }

    public static int calcuateTotalHours(int arr[],int h)
    {
        int totalHours=0;
         for(int i=0;i<arr.length;i++)
         { 
              totalHours+= Math.ceil((double) arr[i] /(double) h);
         }
      return totalHours;
    }
}
