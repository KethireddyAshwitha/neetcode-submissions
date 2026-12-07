class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length(); int m = s2.length();

        if(n > m){
            return false;
        }

        int[] arr = new int[26];

        for(int i = 0; i < n; i++){
            char ch = s1.charAt(i);
            arr[ch-'a']++;
        }

        int i = 0;
        int j = 0;
        int[] temp = new int[26];

        while(i < n){
            char ch = s2.charAt(i);
            temp[ch-'a']++;
            i++;
        }

        boolean flag1 = checkSubString(arr, temp);
        if(flag1)return true;
    
        while(i < m){
            char ch1 = s2.charAt(j);
            char ch2 = s2.charAt(i);

            temp[ch1-'a']--;
            temp[ch2-'a']++;

            boolean flag = checkSubString(arr, temp);

            if(flag)return true;

            j++;
            i++;
        }
        
        
        return false;
    
    }
    public boolean checkSubString(int[] arr, int[] temp){
        for(int i = 0; i < 26; i++){
           if(arr[i] > 0 || temp[i] > 0){
            if(arr[i] != temp[i])return false;
           }
        }
        return true;
    }
}
