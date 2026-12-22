class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> temp = new ArrayList<>();

        generate(0, 0, "", n, temp);
        return temp;
    }
    public void generate(int open, int close, String word, int n, List<String> temp){
        if((open == close) && (open + close) ==  2 * n){
            temp.add(word);
            return;
        }

        if(close > open || open > n)return;

        generate(open + 1, close, word+'(', n, temp);

        generate(open, close + 1, word+')', n, temp);
    }
}
