class Solution {
    public int longestConsecutive(int[] nums) {

        //creating hashset to remove duplicates
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }

        int longestSeq = 0;
        //intelligent search
        for(int num:set)
        {
             int currentSeq=1;
            if(!set.contains(num-1))
            {
                int start = num;
               
                while(set.contains(start+1)) 
                { 
                     start++;
                     currentSeq++;
                }
            }
            longestSeq = Math.max(longestSeq,currentSeq);
        }

        return longestSeq;


    }
}
