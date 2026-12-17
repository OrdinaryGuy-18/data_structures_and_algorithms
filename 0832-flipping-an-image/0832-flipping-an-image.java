class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int totalRows=image.length;
        int totalCols=image[0].length;
        for(int row=0;row<totalRows;row++){
            for(int col=0;col<totalCols/2;col++){
                int temp=1-image[row][col];
                image[row][col]=1-image[row][totalCols-col-1];
                image[row][totalCols-col-1]=temp;
            }
            if(totalCols%2==1) image[row][totalCols/2]=1-image[row][totalCols/2];
        }
        return image;
    }
}