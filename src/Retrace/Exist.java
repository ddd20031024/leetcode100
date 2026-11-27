package Retrace;

public class Exist {
    public static boolean exist(char[][] board, String word) {
        if (word.isEmpty()) {
            return true;
        }
        if (board.length == 0 || board[0].length == 0) {
            return false;
        }

        boolean[][] visited =
                new boolean[board.length][board[0].length];

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (backtrace(board, word, row, col, 0, visited)) {
                    return true; // 某个起点能找到，整个搜索成功
                }
                // 当前起点失败，继续尝试下一个格子
            }
        }

        return false; // 所有起点都失败，才返回 false
    }
    public static boolean backtrace(char[][] board, String word,
                                    int row, int col, int index,
                                    boolean[][] visited) {
        // 越界，或当前路径已经使用过这个格子
        if (row < 0 || row >= board.length ||
                col < 0 || col >= board[0].length ||
                visited[row][col]) {
            return false;
        }

        // 当前字符不匹配，这条路不用继续走
        if (board[row][col] != word.charAt(index)) {
            return false;
        }

        // 最后一个字符也匹配成功
        if (index == word.length() - 1) {
            return true;
        }

        visited[row][col] = true;

        boolean found =
                backtrace(board, word, row, col + 1, index + 1, visited) ||
                        backtrace(board, word, row + 1, col, index + 1, visited) ||
                        backtrace(board, word, row, col - 1, index + 1, visited) ||
                        backtrace(board, word, row - 1, col, index + 1, visited);

        visited[row][col] = false; // 回溯：恢复，供其他路径使用
        return found;
    }
    public static void main(String[] args) {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
       String word = "SEE";
       boolean exist = exist(board, word);
       System.out.println(exist);
    }
}
