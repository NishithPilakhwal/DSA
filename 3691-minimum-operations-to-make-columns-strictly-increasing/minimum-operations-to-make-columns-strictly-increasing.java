class Solution {
    public int minimumOperations(int[][] grid) {
       int op=0;
       for(int i =0;i<grid[0].length;i++)
       {
        for(int j=1;j<grid.length;j++)
        {
          if(grid[j][i]<=grid[j-1][i]) //comparing with the previous column val;
          {
           op += grid[j-1][i]-grid[j][i]+1;//no of step is difference plus one as its STRICTLY increasing;


           grid[j][i] +=grid[j-1][i]-grid[j][i]+1; //updating the grid[i][j] to make it ready to be compared to the net value instead of comparing with unupdated val;
          }
        }
       } 
       return op;
    }
}