public class NKnights {
    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];
        // We start at cell (0, 0) and want to place 4 knights on a 4x4 board
        knights(board, 0, 0, 4);
    }

    static void knights(boolean[][] board, int row, int col, int knights) {
        // Base Case 1: All knights successfully placed
        if (knights == 0) {
            display(board);
            System.out.println();
            return;
        }

        // Base Case 2: Reached the absolute end of the board without placing all knights
        if (row == board.length - 1 && col == board.length) {
            return;
        }

        // Boundary Logic: If column goes out of bounds, wrap to the start of the next row
        if (col == board.length) {
            knights(board, row + 1, 0, knights);
            return;
        }

        // Choice 1: Place the knight if it is safe to do so
        if (isSafe(board, row, col)) {
            board[row][col] = true;
            knights(board, row, col + 1, knights - 1); // Move to next cell, decremented knight count
            board[row][col] = false; // Backtracking step (undoing the choice)
        }

        // Choice 2: Skip the current cell and move forward with the same knight count
        knights(board, row, col + 1, knights);
    }

    private static boolean isSafe(boolean[][] board, int row, int col) {
        // Check Up 2, Left 1
        if (isValid(board, row - 2, col - 1)) {
            if (board[row - 2][col - 1]) {
                return false;
            }
        }

        // Check Up 1, Left 2
        if (isValid(board, row - 1, col - 2)) {
            if (board[row - 1][col - 2]) {
                return false;
            }
        }

        // Check Up 2, Right 1
        if (isValid(board, row - 2, col + 1)) {
            if (board[row - 2][col + 1]) {
                return false;
            }
        }

        // Check Up 1, Right 2
        if (isValid(board, row - 1, col + 2)) {
            if (board[row - 1][col + 2]) {
                return false;
            }
        }

        return true;
    }

    // Helper function to prevent ArrayIndexOutOfBoundsException
    static boolean isValid(boolean[][] board, int row, int col) {
        if (row >= 0 && row < board.length && col >= 0 && col < board.length) {
            return true;
        }
        return false;
    }

    private static void display(boolean[][] board) {
        for (boolean[] row : board) {
            for (boolean element : row) {
                if (element) {
                    System.out.print("K ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
}