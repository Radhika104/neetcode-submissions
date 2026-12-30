class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        //using prefix and sufix we will calculate the product of array without itself

        //calculating the prefix product
        int[] prefix=new int[nums.length];
        int product=1;
        int n=nums.length;
        prefix[0] = 1;
        for(int i=1;i<n;i++)
        {
            product = product*nums[i-1];
            prefix[i]=product;
        }


        //now need to calculate the suffix
        int[] result = new int[nums.length];
        product=1;
        for(int i=n-1;i>=0;i--)
        {
            result[i] = product*prefix[i];
            product = product*nums[i];    
        }
         return result;


    }

}  
