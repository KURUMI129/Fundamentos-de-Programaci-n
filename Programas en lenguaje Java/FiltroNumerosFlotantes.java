import java.util.Scanner;
public class FiltroNumerosFlotantes {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int tamano = 20;
        float[] numeros = new float[tamano];
        float numeroFiltro;
        System.out.println("--- FILTRO DE NÚMEROS FLOTANTES ---");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = leer.nextFloat();
        }
        System.out.print("\nIngresa un número límite (filtro): ");
        numeroFiltro = leer.nextFloat();
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Los números menores o iguales a " + numeroFiltro + " son:");
        for (int i = 0; i < tamano; i++) {
            if (numeros[i] <= numeroFiltro) {
                System.out.println("- " + numeros[i]);
            }
        }
        leer.close();
    }
}