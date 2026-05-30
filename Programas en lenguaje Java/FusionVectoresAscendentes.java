import java.util.Scanner;
public class FusionVectoresAscendentes {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int tamano = 20;
        int tamanoTotal = tamano * 2;
        int[] vectorA = new int[tamano];
        int[] vectorB = new int[tamano];
        int[] vectorC = new int[tamanoTotal];
        int contA = 0, contB = 0, contC = 0;
        System.out.println("--- FUSIÓN DE VECTORES ORDENADOS ---");
        System.out.println("Escribe " + tamano + " números para el vector A (de manera ascendente):");
        for (int i = 0; i < tamano; i++) {
            System.out.print("A[" + (i + 1) + "]: ");
            vectorA[i] = leer.nextInt();
        }
        System.out.println("\nEscribe " + tamano + " números para el vector B (de manera ascendente):");
        for (int i = 0; i < tamano; i++) {
            System.out.print("B[" + (i + 1) + "]: ");
            vectorB[i] = leer.nextInt();
        }
        while (contC < tamanoTotal) {
            if (contA < tamano && (contB >= tamano || vectorA[contA] < vectorB[contB])) {
                vectorC[contC++] = vectorA[contA++];
            } else if (contB < tamano) {
                vectorC[contC++] = vectorB[contB++];
            }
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
        for (int i = 0; i < tamanoTotal; i++) {
            System.out.print(vectorC[i] + " | ");
        }
        System.out.println();
        leer.close();
    }
}