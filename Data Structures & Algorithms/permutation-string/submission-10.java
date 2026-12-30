class Solution {
    public boolean checkInclusion(String s, String t) {

        if(s.length()>t.length()) return false;

         int freqs[] = new int[26];
        int freqt [] = new int[26];

        int n=s.length();
        int m=t.length();

        //insert into the freqs
        for(int i=0;i<n;i++) freqs[s.charAt(i)-'a']++;

        int i=0;
        int j=0;

        while(j<m)
        {
            freqt[t.charAt(j)-'a']++;

            //we will shrink if the window will exceed j-i+1 > n
            if((j-i+1)>n)
            {
                freqt[t.charAt(i)-'a']--;
                i++;
            }

            if(matched(freqs,freqt)) return true;
            j++;
        }

        return false;

    }

    public static boolean matched(int[] freq1, int[] freq2)
    {
        for(int i=0;i<freq1.length;i++)
        {
            if(freq1[i]!=freq2[i]) return false;
        }

        return true;
    }

    public static String sortSubstring(
            String str, int start, int end) {

        char[] charArray =
                str.substring(start, end).toCharArray();

        Arrays.sort(charArray);

        return new String(charArray);
    }
}
