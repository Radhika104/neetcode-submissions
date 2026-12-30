class Solution {
    public boolean checkInclusion(String s1, String s2) {

         if (s1.length() > s2.length()) {
            return false;
        }


        s1 = s1.chars()                  // IntStream of characters
                    .sorted()                 // Sorts ascending
                    .mapToObj(c -> String.valueOf((char) c)) 
                    .collect(Collectors.joining());

        int k=s1.length();
        int left=0;
        int n = s2.length();

        while(left<=n-k)
        {
            int right = left + k;

             String sortedSubstring = sortSubstring(s2,left,right);
             if(sortedSubstring.equals(s1)) return true;
        
             left++;
        }
        return false;
    }

    public static String sortSubstring(
            String str, int start, int end) {

        char[] charArray =
                str.substring(start, end).toCharArray();

        Arrays.sort(charArray);

        return new String(charArray);
    }
}
