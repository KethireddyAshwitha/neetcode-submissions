class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();

        int n = arr.length;

        int i = 0;
        int j = arr.length - 1;
        char ch1 = ' ';
        char ch2 = ' ';

        while (i <= j) {
             ch1 = arr[i];
             ch2 = arr[j];

            if((i < n) && (!(ch1 >= 'A' && ch1 <= 'Z') && !(ch1 >= 'a' && ch1 <= 'z')
                && !(ch1 >= '0' && ch1 <= '9'))) {
                i++;
                continue;
               
            }

            if((j >= 0) &&  (!(ch2 >= 'A' && ch2 <= 'Z') && !(ch2 >= 'a' && ch2 <= 'z')
                && !(ch2 >= '0' && ch2 <= '9'))) {
                j--;
                continue;
            }

            char lower1 = Character.toLowerCase(ch1);
            char lower2 = Character.toLowerCase(ch2);

            System.out.println(lower1+" "+lower2+" "+i+" "+j);

            if (lower1 != lower2)
                return false;

            i++; j--;
           
        }
        return true;
    }
}
