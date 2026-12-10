class Solution {

    private int dfs(int[][] grid, int i, int j) {
        if(grid[i][j] == 0) {
            return 0;
        }
        grid[i][j] = 0;

        int up = 0, down = 0, left = 0, right = 0;

        if(i > 0) {
            up = dfs(grid, i - 1, j);
        }
        if(i < grid.length - 1) {
            down = dfs(grid, i + 1, j);
        }
        if(j > 0) {
            left = dfs(grid, i, j - 1);
        }
        if(j < grid[0].length - 1) {
            right = dfs(grid, i, j + 1);
        }

        return 1 + up + down + left + right;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int area = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    area = Math.max(area, dfs(grid, i, j));
                }
            }
        }

        return area;
    }
}