package Graphs;

import java.util.Arrays;

public class noOfIsland {

    static int[] x = {-1, 1, 0, 0} ;
    static int[] y = {0, 0, -1, 1} ;

    public static int dfs(int[][] grid,  int n, int m, int i, int j, boolean[][] vis){
        vis[i][j] = true ;
        int area = 1 ;

        for(int k = 0 ; k < 4 ; k++ ) {
            int row = i + x[k];
            int col = j + y[k];

            if (isValid(row, col, n, m) && grid[row][col] == 1 && !vis[row][col]) {
                 area += dfs(grid, n, m, row, col, vis);
            }
        }
        return area ;
    }

    public static boolean isValid(int i, int j, int n, int m){

        if( i < 0 || i >= n || j < 0 || j >= m){
            return false ;
        }
        return true ;
    }

//    public static int numIslands(int[][] grid) {
//
//        int n = grid.length ;
//        int m = grid[0].length ;
//        int res = 0 ;
//        boolean[][] vis = new boolean[n][m] ;
//
//
//        for(int i = 0 ; i < n ; i++){
//            for(int j = 0 ; j < m ; j++){
//                if(grid[i][j] == 1 && !vis[i][j]){
//                    dfs(grid, n, m, i, j, vis);
//                    res++ ;
//                }
//            }
//        }
//        return res ;
//    }

    public static int maxAreaIslands(int[][] grid) {

        int n = grid.length ;
        int m = grid[0].length ;
        int maxArea = 0 ;
        boolean[][] vis = new boolean[n][m] ;


        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 1 && !vis[i][j]){
                    int area = dfs(grid, n, m, i, j, vis);
                    maxArea = Math.max(area, maxArea) ;
                }
            }
        }
        return maxArea ;
    }

    public static void main(String[] args) {

        int[][] grid = {
                {1, 0, 1, 1, 0},
                {1, 0, 0, 1, 0},
                {0, 1, 0, 0, 0},
                {1, 0, 0, 0, 0}
        };

        System.out.println(maxAreaIslands(grid));

    }
}
