class Solution { //type: decision
    private static final int xMove[]={2, 1, -1, -2, -2, -1, 1, 2};
    private static final int yMove[]={1, 2, 2, 1, -1, -2, -2, -1};

    private static boolean findTour(int grid[][],int curr_row,int curr_col,
    int moveCount,int gridDimension){
        if(moveCount==gridDimension*gridDimension){
            return true;
        }
        for(int pass=0;pass<8;++pass){
            int next_row=curr_row + xMove[pass];
            int next_col=curr_col + yMove[pass];

            if(next_row>=0 && next_row<gridDimension && next_col>=0 && next_col<gridDimension && grid[next_row][next_col]==moveCount){
                if(findTour(grid,next_row,next_col,moveCount+1,gridDimension)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean checkValidGrid(int[][] grid){
        int gridDimension=grid.length;

        if(gridDimension==1){return true;}
        if(gridDimension==2 || gridDimension==3 || gridDimension==4){ //edge case(mathematically not possible)
            return false;
        }
        return findTour(grid,0,0,1,gridDimension);
    }
}