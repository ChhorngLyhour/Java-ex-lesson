public class Ex2Ch4 {
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3,4},
                          {5,6,7,8},
                          {9,10,11,12},
                          {13,14,15,16}};                 
        int rows = matrix.length;  // digit rows, get num from row in matrex
        int cols = matrix[0].length; // digit cols, get num from cols in matrex
    // Display the top-left to bottom-right diagonal(upper triangle)
    for(rows = 0; rows <= 4 - 1; rows++){
        int i =rows;
        int j =0;
        while(i >= 0){
            System.out.print(+matrix[i][j]+" ");
            i = i - 1;  // Move up (decrease row index)
            j = j + 1;  // Move right (increase column index)
        }
        // Move to the next line after printing one diagonal
        System.out.println();
    }
    // Display the bottom-left to top-right diagonal(lower triangle)
    for(cols = 1; cols <= 4 - 1; cols++){
        int i = 4 - 1 ; 
        int j = cols;
        while(j <= 4 - 1){
            System.out.print(matrix[i][j]+" ");
            i = i - 1;
            j = j + 1;
        }
        System.out.println();
    }
    }
}