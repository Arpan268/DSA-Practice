class Solution {

    private void dfs(int[][] matrix, int node, int[] visited) {
        for (int i = 0; i < matrix[0].length; i++) {
            if (visited[i] != 1 && matrix[node][i] == 1) {
                visited[i] = 1;
                dfs(matrix, i, visited);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int visited[] = new int[isConnected.length];
        int count = 0;

        for (int i = 0; i < isConnected.length; i++) {
            if (visited[i] != 1) {
                count++;
                visited[i] = 1;
                dfs(isConnected, i, visited);
            }
        }

        return count;
    }
}