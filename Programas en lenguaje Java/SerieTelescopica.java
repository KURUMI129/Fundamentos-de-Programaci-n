import java.util.Scanner;
public class SerieTelescopica {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n, resultado = 1;
        System.out.println("Escribe un número");
        n = leer.nextInt();
        for (int i = 2; i <= n; i++){
            resultado = resultado * i / (i - 1);
            System.out.print(i+ "/" );
            System.out.println(i - 1);
        }
        System.out.println("El resultado es: " + resultado);
        leer.close();
    }
}