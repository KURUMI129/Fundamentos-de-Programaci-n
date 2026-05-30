import java.util.Scanner;
public class MatrizMayorMenor {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n = 3;
        double[][] matriz = new double[n][n];
        double mayor = -Double.MAX_VALUE;
        double menor = Double.MAX_VALUE;
        int filaMayor = 0, colMayor = 0, filaMenor = 0, colMenor = 0;
        System.out.println("--- BUSCADOR DE EXTREMOS EN MATRIZ " + n + "x" + n + " ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Ingresa el valor para la posición [" + i + "," + j + "]: ");
                matriz[i][j] = leer.nextDouble();
                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                    filaMayor = i;
                    colMayor = j;
                }
                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                    filaMenor = i;
                    colMenor = j;
                }
            }
        }
        System.out.println("\nEl número mayor es: " + mayor + " y está en la posición [" + filaMayor + "," + colMayor + "]");
        System.out.println("El número menor es: " + menor + " y está en la posición [" + filaMenor + "," + colMenor + "]");
        leer.close();
    }
}