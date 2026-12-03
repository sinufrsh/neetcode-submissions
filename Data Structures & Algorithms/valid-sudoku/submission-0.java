class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        for (int row = 0; row < 9; row++) {
            Set<Character> set = new HashSet<>();

            for (int col = 0; col < 9; col++) {
                char ch = board[row][col];

                if (ch == '.') continue;

                if (!set.add(ch)) {
                    return false;
                }
            }
        }

         for (int col = 0; col < 9; col++) {
            Set<Character> set = new HashSet<>();

            for (int row = 0; row < 9; row++) {
                char ch = board[row][col];

                if (ch == '.') continue;

                if (!set.add(ch)) {
                    return false;
                }
            }
        }

        for(int boxrow=0;boxrow<3;boxrow++){
            for(int boxcol=0;boxcol<3;boxcol++){
                Set<Character> set = new HashSet<>();

                int startRow = boxrow * 3;
                int startCol = boxcol * 3;
              
              for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {

                        char ch = board[startRow + i][startCol + j];

                        if (ch == '.') continue;

                        if (!set.add(ch)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;

    }
}
