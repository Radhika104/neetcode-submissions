class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        //we need to find first after mid, which part of array is sorted, everytime any of one of the part will be sorted
        //then we get to know which sub array we need to search our target
        while(start<=end)
        {
            int mid = start+ (end-start)/2;

            if(target==nums[mid]) return mid;
            
            //if left part is sorted
            if(nums[start]<=nums[mid])
            {
                 //search for target
                 if(target>=nums[start] && target<nums[mid]) end=mid-1;
                 else start=mid+1;

            }
            else //right part of array is sorted
            {

                 if(target<=nums[end] && target>nums[mid]) start=mid+1;
                 else end=mid-1;

            }
           
        }


        return -1;
    }
}
