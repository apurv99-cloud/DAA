public class Apurv{
    public static void main(String [] args){
        int [][] a = {
            {1,2,3},
            {4,5,6}};

            int[][] b = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int rowsA = a.length;
        int colA = a[0].length;
        
        int rowsB = b.length;
        int colB = b[0].length;

        if(rowsA != colB){
            System.out.println("Matrix multiplication is not possible"); return;
        }
            int[][] result = new int[rowsA][colsB];
            for(int i = 0; i< rowsA; i++){
                for(int j = 0; j<colB; j++){
                    for(int k = 0; k< colA; k++){
                      result[i][j] += a[i][k] * b[k][j];
                    }
                }
            }
              for (int i = 0; i < rowsA; i++) {

            for (int j = 0; j < colsB; j++) {

                System.out.print(result[i][j] + " ");
            }

            System.out.println();
        }

        
        }
 }
