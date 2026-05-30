public class MatrizZigZag {
    public static void main(String[] args) {
        int N = 20, contador;
        int[][] matriz = new int[N][N];
        for (int i = 0; i < N; i++) {
            if (i % 2 == 0) {
                contador = 0;
                for (int j = 0; j < N; j++) {
                    contador++;
                    matriz[i][j] = contador;
                }
            } else {
                contador = N + 1;
                for (int j = 0; j < N; j++) {
                    contador--;
                    matriz[i][j] = contador;
                }
            }
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}