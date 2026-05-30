import java.util.Scanner;
public class CalculadoraIVA {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int a = 1, b, iva;
        do {
            System.out.println("Escribe el precio del producto de la clienta " + a + ":");
            b = leer.nextInt();
            iva = (int) (b * .16);
            iva = b + iva;
            System.out.println("La clienta " + a + " va a pagar: $" + iva);
            a++;
        } while (a <= 15);
        leer.close();
    }
}