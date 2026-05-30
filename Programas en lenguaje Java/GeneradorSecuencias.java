import java.util.Scanner;
public class GeneradorSecuencias {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double LI, LS, INC;
        System.out.println("Escribe el límite inferior:");
        LI = leer.nextDouble();
        System.out.println("Ahora el límite superior:");
        LS = leer.nextDouble();
        System.out.println("Por último el incremento (positivo o negativo):");
        INC = leer.nextDouble();
        System.out.println("\n--- Secuencia Generada ---");
        if (INC > 0) {
            for (double i = LI; i <= LS; i = i + INC) {
                System.out.printf("%.1f\n", i);
            }
        } else if (INC < 0) {
            for (double i = LS; i >= LI; i = i + INC) {
                System.out.printf("%.1f\n", i);
            }
        } else {
            System.out.println("El incremento no puede ser cero.");
        }
        leer.close();
    }
}