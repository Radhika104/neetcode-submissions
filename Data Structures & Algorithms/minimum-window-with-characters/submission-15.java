class Solution {
    public String minWindow(String s, String t) {

    if (t.length() == 0 || s.length() < t.length()) {
    return "";
}

      int[] freq=new int[256];

      int n=s.length();
      int m=t.length();

      for(int i=0;i<m;i++) freq[t.charAt(i)]++;

      int minLength = Integer.MAX_VALUE;
      int startIndex = -1;
      int count=0;
      int i=0;
      int j=0;

      while(j<n)
      {
          if(freq[s.charAt(j)]>0) count=count+1;

          freq[s.charAt(j)]--;

          while(count==m && i <= j)
          {
               if((j-i+1)<minLength)
               {
               minLength = (j-i+1);
               startIndex = i;
               }
               if(freq[s.charAt(i)]==0) count--;
               freq[s.charAt(i)]++;
               i++;
          }

          j++;

      }

    return startIndex == -1 ? "" : s.substring(startIndex, startIndex + minLength);
        
    }
}
