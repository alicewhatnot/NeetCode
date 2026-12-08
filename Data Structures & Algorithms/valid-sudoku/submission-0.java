class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Character, HashSet<Character>> rows = new HashMap<>();
        for (int i = 0; i < 9; i++) {
            rows.put((char) i, new HashSet<>());
        }

        HashMap<Character, HashSet<Character>> cols = new HashMap<>();
        for (int i = 0; i < 9; i++) {
            cols.put((char) i, new HashSet<>());
        }

        HashMap<String, HashSet<Character>> sqrs = new HashMap<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                String key = i + "," + j;
                sqrs.put(key, new HashSet<>());
            }
        }

        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                if (!(board[y][x] == '.')) {
                    if (!rows.get((char) y).contains(board[y][x])) {
                        rows.get((char) y).add(board[y][x]);
                    } else {
                        return false;
                    }

                    if (!cols.get((char) x).contains(board[y][x])) {
                        cols.get((char) x).add(board[y][x]);
                    } else {
                        return false;
                    }

                    String key = (y / 3) + "," + (x / 3);
                    if (!sqrs.get(key).contains(board[y][x])) {
                        sqrs.get(key).add(board[y][x]);
                    } else {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}



