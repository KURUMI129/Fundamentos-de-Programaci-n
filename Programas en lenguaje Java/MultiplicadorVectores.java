import java.util.Scanner;
public class MultiplicadorVectores {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int tamano = 20;
        int[] vectorA = new int[tamano];
        int[] vectorB = new int[tamano];
        int[] vectorC = new int[tamano];
        System.out.println("--- MULTIPLICACION CRUZADA DE VECTORES ---");
        System.out.println("Llenando el vector A:");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingresa el número " + (i + 1) + " para el vector A: ");
            vectorA[i] = leer.nextInt();
        }
        System.out.println("\nLlenando el vector B:");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingresa el número " + (i + 1) + " para el vector B: ");
            vectorB[i] = leer.nextInt();
        }
        for (int i = 0; i < tamano; i++) {
            vectorC[i] = vectorA[i] * vectorB[(tamano - 1) - i];
        }
        System.out.println("\n--- RESULTADOS ---");
        System.out.print("A = | ");
        for (int i = 0; i < tamano; i++) {
            System.out.print(vectorA[i] + " | ");
        }
        System.out.println();
        System.out.print("B = | ");
        for (int i = 0; i < tamano; i++) {
            System.out.print(vectorB[i] + " | ");
        }
        System.out.println();
        System.out.print("C = | ");
        for (int i = 0; i < tamano; i++) {
            System.out.print(vectorC[i] + " | ");
        }
        System.out.println();
        leer.close();
    }
}