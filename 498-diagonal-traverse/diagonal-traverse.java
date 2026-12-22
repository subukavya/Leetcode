class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int rows = mat.length;
        int columns = mat[0].length;

        int[] result = new int[rows * columns];
        int index = 0;

        for(int diagonal = 0; diagonal < rows + columns - 1; diagonal++) {

            if(diagonal % 2 == 0) {

                for(int row = rows - 1; row >= 0; row--) {
                    int col = diagonal - row;

                    if(col >= 0 && col < columns) {
                        result[index++] = mat[row][col];
                    }
                }
            }
            else {

                for(int row = 0; row < rows; row++) {
                    int col = diagonal - row;

                    if(col >= 0 && col < columns) {
                        result[index++] = mat[row][col];
                    }
                }
            }
        }

        return result;
    }
}