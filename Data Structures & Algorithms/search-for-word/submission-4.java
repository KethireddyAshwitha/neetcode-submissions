class Solution {
    public boolean exist(char[][] board, String word) {
        
        int n = board.length; int m = board[0].length;
        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(board[i][j] == word.charAt(0)){
                    
                    for(int k = 0; k < n; k++){
                        Arrays.fill(visited[k], false);
                    }

                    visited[i][j] = true;
                    boolean flag = search(1, i, j, board, word, visited);
                    if(flag)return true;
                }
            }
        }
        return false;
    }

    public boolean search(int i, int x, int y, char[][] board, String word, boolean[][] visited){
       
       
        int n = board.length; int m = board[0].length;

        if(i >= word.length())return true;

        if((x < 0 || x >= board.length) || (y < 0 || y >= board[0].length)){
            return false;
        }

        
       
        System.out.println(i+" "+x+" "+y);

        boolean fl = false;
        
        if(x < n-1){
            if(!visited[x+1][y] && board[x+1][y] == word.charAt(i)){
                visited[x+1][y] = true;
                fl = search(i+1, x+1, y, board, word, visited);
            }
        }
        
         boolean f2 = false;

        if(x > 0){
            if(!visited[x-1][y] && board[x-1][y] == word.charAt(i)){
                visited[x-1][y] = true;
                f2 = search(i+1, x-1, y, board, word, visited);
            }
        }

        boolean f3 = false;
         if(y < m-1){
            if(!visited[x][y+1] && board[x][y+1] == word.charAt(i)){
                visited[x][y+1] = true;
                f3 = search(i+1, x, y+1, board, word, visited);
            }
        }
        
    
        boolean f4 = false;

         if(y > 0){
            if(!visited[x][y-1] && board[x][y-1] == word.charAt(i)){
                visited[x][y-1] = true;
                f4 = search(i+1, x, y-1, board, word, visited);
            }
        }

        visited[x][y] = false;
        boolean flag1 = fl || f2;
        boolean flag2 = f3 || f4;

        return flag1 || flag2;
    }
}
