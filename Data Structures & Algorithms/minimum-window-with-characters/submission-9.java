class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length())return "";
        int n = s.length(); int m = t.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0;  i < m; i++){
            char ch = t.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int i = 0; int j = 0;
        int count = 0;
        HashMap<Character, Integer> temp = new HashMap<>();
        int minLen = Integer.MAX_VALUE;
        String word = "";
        int minStart = -1; int minEnd = -1;

        while(j < n){
            char ch = s.charAt(j);

            if(map.containsKey(ch)){
                temp.put(ch, temp.getOrDefault(ch, 0)+1);

                if(temp.get(ch).intValue() == map.get(ch).intValue()){
                    count++;
                }
            }

            while(count == map.size()){
               // System.out.println(minStart+" "+minEnd);
                 if(minStart == -1 || ((minEnd-minStart) > (j-i))){
                    minStart = i;
                    minEnd = j;
                }
               
                char ch1 = s.charAt(i);
                if(temp.containsKey(ch1)){
                    temp.put(ch1, temp.get(ch1) - 1);
                    if(temp.get(ch1) < map.get(ch1)){
                        count -= 1;
                    }
                    if(temp.get(ch1) == 0){
                        temp.remove(ch1);
                    }
                }
            
                i++;
            }

            j++;
        }

        if(minStart == -1)return "";

        return s.substring(minStart, minEnd+1);
    }
}
