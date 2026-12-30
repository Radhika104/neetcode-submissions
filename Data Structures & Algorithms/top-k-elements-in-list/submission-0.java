class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //bucket sort
        //creating the frequency map 
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] result=new int[k];

        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        } 

        //puting all the values in required bucket according to there frequencies
        //list of array
        List<Integer>[] bucket = new List[nums.length+1];

        for(int key:map.keySet())
        {
            int freq = map.get(key);
            if(bucket[freq] == null) bucket[freq] = new ArrayList<>();
            bucket[freq].add(key);
        }

        //gathering top k frequenct elements
        int index = 0;
        for(int i=bucket.length-1;i>0 && index<k;i--)
        {
            if(bucket[i]!=null)
            {
                for(int num:bucket[i])
                {
                    result[index++]=num;
                    if(index==k) break;
                }
            }
        }

        return result;

    }
}
