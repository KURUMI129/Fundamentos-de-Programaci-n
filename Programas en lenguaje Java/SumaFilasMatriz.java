import java.util.Scanner;
public class SumaFilasMatriz {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int filas = 5;
        int columnas = 3;
        int[][] matriz = new int[filas][columnas];
        int[] vector = new int[filas];
        int suma;
        System.out.println("Ingresa los valores para la matriz de " + filas + "x" + columnas + ":");
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                System.out.print("Introduce el número para la posición [" + r + "," + c + "]: ");
                matriz[r][c] = leer.nextInt();
            }
        }
        for (int r = 0; r < filas; r++) {
            suma = 0;
            for (int c = 0; c < columnas; c++) {
                suma = suma + matriz[r][c];
            }
            vector[r] = suma;
        }
        System.out.println("\n--- Matriz Original ---");
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                System.out.print(matriz[r][c] + "\t");
            }
            System.out.println();
        }
        System.out.println("\n--- Suma de cada Fila (Vector) ---");
        for (int r = 0; r < filas; r++) {
            System.out.print(vector[r] + "\t");
        }
        System.out.println();
        leer.close();
    }
}