import java.util.Scanner;
public class ValidadorParImpar {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int numero;
        System.out.println("Ingrese un número");
        numero = leer.nextInt();
        if ((numero % 2 < 0))
        {
            System.out.println("El " + numero + " cumple con ser negativo y/o impar");
        }
        else
        {
            System.out.println("El " + numero + " no cumple con ser negativo y/o impar");
        }
        leer.close();
    }
}