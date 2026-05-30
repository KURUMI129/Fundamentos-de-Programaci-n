import java.util.Scanner;
public class VerificadorSumasIguales {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int filas = 10;
        int columnas = 5;
        int[][] matriz = new int[filas][columnas];
        int[] vector = new int[filas];
        int suma;
        System.out.println("--- VERIFICADOR DE SUMAS MATRICIALES ---");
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
        boolean sumasIguales = true;
        for (int r = 1; r < filas; r++) {
            if (vector[r] != vector[0]) {
                sumasIguales = false;
                break;
            }
        }
        System.out.println("\n--- RESULTADO DE VERIFICACIÓN ---");
        if (sumasIguales) {
            System.out.println("Todas las sumas de los renglones son IGUALES.");
        } else {
            System.out.println("No todas las sumas de los renglones son iguales.");
        }
        System.out.println("\n--- MATRIZ ORIGINAL ---");
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                System.out.print(matriz[r][c] + "\t");
            }
            System.out.println();
        }
        System.out.println("\n--- VECTOR DE SUMAS ---");
        for (int r = 0; r < filas; r++) {
            System.out.print(vector[r] + "\t");
        }
        System.out.println();
        leer.close();
    }
}