public class Maze {
    public static void main(String[] args) {
        System.out.println(count(3,3));
        path("",3,3);
    }
    static int count(int r, int c){
        if (r==1 || c==1){
            return 1;
        }
        int left= count(r-1,c);
        int right= count(r,c-1);
        return left+right;
    }
    // path printing 
    static void path(String p, int r, int c) {
    if (r == 1 && c == 1) {
        System.out.println(p);
        return;
    }

    if (r > 1) {
        path(p + 'D', r - 1, c);  // Move Down
    }
    if (c > 1) {
        path(p + 'R', r, c - 1);  // Move Right
    }
    }
    // Diagonal 
    static void pathDiagonal(String p, int r, int c) {
    if (r == 1 && c == 1) {
        System.out.println(p);
        return;
    }

    // Move Diagonally
    if (r > 1 && c > 1) {
        pathDiagonal(p + 'D', r - 1, c - 1);
    }
    // Move Down
    if (r > 1) {
        pathDiagonal(p + 'V', r - 1, c);
    }
    if (c > 1) {
        pathDiagonal(p + 'H', r, c - 1);
    }
    }
    // OBSTACLE
    static void pathRestrictions(String p, boolean[][] maze, int r, int c) {
    if (r == maze.length - 1 && c == maze[0].length - 1) {
        System.out.println(p);
        return;
    }

    // Stop if current cell is an obstacle
    if (!maze[r][c]) {
        return;
    }

    if (r < maze.length - 1) {
        pathRestrictions(p + 'D', maze, r + 1, c);
    }
    if (c < maze[0].length - 1) {
        pathRestrictions(p + 'R', maze, r, c + 1);
    }
    }
// ALL PATHS WALA
static void allPath(String p, boolean[][] maze, int r, int c) {
    if (r == maze.length - 1 && c == maze[0].length - 1) {
        System.out.println(p);
        return;
    }

    if (!maze[r][c]) {
        return;
    }

    // 1. BACKTRACKING STEP: Mark current block as visited (false)
    maze[r][c] = false;

    if (r < maze.length - 1) {
        allPath(p + 'D', maze, r + 1, c); // Move Down
    }
    if (c < maze[0].length - 1) {
        allPath(p + 'R', maze, r, c + 1); // Move Right
    }
    if (r > 0) {
        allPath(p + 'U', maze, r - 1, c); // Move Up
    }
    if (c > 0) {
        allPath(p + 'L', maze, r, c - 1); // Move Left
    }

    // 2. BACKTRACKING STEP: Restore the block (true) as function returns
    maze[r][c] = true;
}
}

