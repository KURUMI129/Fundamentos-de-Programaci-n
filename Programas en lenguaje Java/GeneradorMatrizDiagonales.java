public class GeneradorMatrizDiagonales {
    public static void main(String[] args) {
        int N = 20;
        int[][] matriz1 = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i == j || i == N - 1 - j) {
                    matriz1[i][j] = 0;
                }
                else {
                    matriz1[i][j]= 1;
                }
            }
        }
        for (int i = 0; i < N; i++){
            for (int j = 0; j < N; j++){
                System.out.print(matriz1[i][j] + "\t");
            }
            System.out.println();
        }
    }
}