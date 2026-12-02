class Solution {
    
    private void dfs(int[][] matrix, int node) {
        for(int i = 0; i < matrix[0].length; i++) {
            if(node != i && matrix[node][i] == 1) {
                matrix[node][i] = 2;
                dfs(matrix, i);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int count = 0;

        for(int i = 0; i < isConnected.length; i++) {
            int sum = 0;
            for(int j = 0; j < isConnected[0].length; j++) {
                if(i != j && isConnected[i][j] == 1) {
                    count++;
                    dfs(isConnected, j);
                }
                sum += isConnected[i][j];
            }
            if(sum == 1) {
                count++;
            }
        }

        return count;
    }
}