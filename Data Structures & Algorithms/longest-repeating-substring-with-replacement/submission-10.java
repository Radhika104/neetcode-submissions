class Solution {
    public int characterReplacement(String s, int k) {
        
       HashMap<Character,Integer> count = new HashMap<>();
       int left=0;
       int right=0;
       int maxLength=0;
       int maxFrequentCount=0;
       int n=s.length();

       while(right<n)
       {
          //update the frequency map
          count.put(s.charAt(right),count.getOrDefault(s.charAt(right),0)+1);

          //update maxFrequentChar;
          maxFrequentCount = Math.max(maxFrequentCount,count.get(s.charAt(right)));

          //check if the window is valid
          while((right-left+1)-maxFrequentCount>k)
          {
             //shrink from the left and also decrease the count;
             count.put(s.charAt(left),count.get(s.charAt(left))-1);
             left++;
          }

          //calcualte the maxLEngth if the window is valid;
          if((right-left+1)-maxFrequentCount<=k) maxLength = Math.max(maxLength,(right-left+1));
          right++;

       }

       return maxLength;
    }
}
