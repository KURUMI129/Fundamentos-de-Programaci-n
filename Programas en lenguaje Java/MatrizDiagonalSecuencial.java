public class MatrizDiagonalSecuencial {
    public static void main(String[] args) {
        int[][] matriz1 = new int[20][20];
        int contador = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (i == j) {
                    contador++;
                    matriz1[i][j] = contador;
                } else {
                    matriz1[i][j] = 0;
                }
            }
        }
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                System.out.print(matriz1[i][j] + "\t");
            }
            System.out.println();
        }
    }
}