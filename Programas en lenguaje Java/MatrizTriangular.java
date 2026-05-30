public class MatrizTriangular {
    public static void main(String[] args) {
        // Programa que muestra una matriz con diagonal principal en 1, 
        // porción superior en 0 y porción inferior en 2.
        int n = 30;
        int[][] matriz1 = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (r == c) {
                    matriz1[r][c] = 1;
                } else if (r < c) {
                    matriz1[r][c] = 0;
                } else {
                    matriz1[r][c] = 2;
                }
            }
        }
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print(matriz1[r][c] + "\t");
            }
            System.out.println();
        }
    }
}