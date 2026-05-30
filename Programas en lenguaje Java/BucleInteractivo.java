import java.util.Scanner;
public class BucleInteractivo {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String palabra;
        do{
            System.out.println("¿Deseas continuar? (S o N)");
            palabra = leer.nextLine();
        } while (!palabra.equals("N"));
        //“mientras que la palabra no sea igual a ‘N’”
        leer.close();
    }
}