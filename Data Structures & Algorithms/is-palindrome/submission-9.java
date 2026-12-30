class Solution {
    public boolean isPalindrome(String s) {
        //reverse string and compare to strings, if same then its a palindrome

        //2. we can take 2 pointers and compare strings
       

        int i=0;
        int j=s.length()-1;

        while(i<j)
        {
            //skip non-alphanumeric character from left
            while(i<j && !Character.isLetterOrDigit(s.charAt(i))) i++;

            while(i<j && !Character.isLetterOrDigit(s.charAt(j))) j--;

            if(Character.toLowerCase(s.charAt(i))!= Character.toLowerCase(s.charAt(j)))
            {
               return false;
            }
            i++;
            j--;
        }

        return true;

    }
}
