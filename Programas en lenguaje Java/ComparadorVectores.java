import java.util.Scanner;
public class ComparadorVectores {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int tamano = 20;
        int[] vector1 = new int[tamano];
        int[] vector2 = new int[tamano];
        int iguales = 0;
        System.out.println("--- COMPARADOR DE VECTORES ---");
        System.out.println("Llenando el primer vector:");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingrese el número " + (i + 1) + " para el vector 1: ");
            vector1[i] = leer.nextInt();
        }
        System.out.println("\nLlenando el segundo vector:");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingrese el número " + (i + 1) + " para el vector 2: ");
            vector2[i] = leer.nextInt();
        }
        for (int i = 0; i < tamano; i++) {
            if (vector1[i] == vector2[i]) {
                iguales++;
            } else {
                break;
            }
        }
        System.out.println("\n--- RESULTADO ---");
        if (iguales == tamano) {
            System.out.println("Los vectores son exactamente iguales");
        } else {
            System.out.println("Los vectores NO son iguales");
        }
        leer.close();
    }
}