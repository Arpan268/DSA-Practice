class Solution {

    int sum = 0;
    private void dfs(int[][] grid, int i, int j) {
        if(grid[i][j] == 0) {
            return;
        }
        sum += grid[i][j];
        grid[i][j] = 0;

        if(i > 0) {
            dfs(grid, i - 1, j);
        }
        if(i < grid.length - 1) {
            dfs(grid, i + 1, j);
        }
        if(j > 0) {
            dfs(grid, i, j - 1);
        }
        if(j < grid[0].length - 1) {
            dfs(grid, i, j + 1);
        }
    }

    public int maxAreaOfIsland(int[][] grid) {
        int area = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    sum = 0;
                    dfs(grid, i, j);
                }
                area = Math.max(area, sum);
            }
        }

        return area;
    }
}