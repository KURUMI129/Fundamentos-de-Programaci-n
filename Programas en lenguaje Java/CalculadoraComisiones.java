import java.util.Scanner;
public class CalculadoraComisiones {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double total, v;
        int contador = 1;
        do {
            System.out.println("\nIngresa el total de ventas del empleado " + contador + ":");
            v = leer.nextDouble();
            if ((v >= 100000) && (v < 300000)) {
                System.out.println("Te recompensaremos con el 3%");
                total = v * 0.03;
                System.out.println("Tu comisión: $" + total);
            } else if ((v >= 300000) && (v < 500000)) {
                System.out.println("Te recompensaremos con el 4%");
                total = v * 0.04;
                System.out.println("Tu comisión: $" + total);
            } else if ((v >= 500000) && (v < 700000)) {
                System.out.println("Te recompensaremos con el 5%");
                total = v * 0.05;
                System.out.println("Tu comisión: $" + total);
            } else if (v >= 700000) {
                System.out.println("Te recompensaremos con el 6%");
                total = v * 0.06;
                System.out.println("Tu comisión: $" + total);
            } else {
                System.out.println("No te daremos bonificación >:3");
            }
            contador++;
        } while (contador <= 10);
        leer.close();
    }
}