import java.util.Scanner;
public class InversorArreglo {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int tamano = 20;
        int[] numeros = new int[tamano];
        System.out.println("--- LECTOR Y REVERSOR DE ARREGLOS ---");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }
        System.out.println("\n--- ARREGLO EN ORDEN INVERSO ---");
        for (int i = tamano - 1; i >= 0; i--) {
            System.out.print("| " + numeros[i] + " ");
        }
        System.out.println("|");
        leer.close();
    }
}