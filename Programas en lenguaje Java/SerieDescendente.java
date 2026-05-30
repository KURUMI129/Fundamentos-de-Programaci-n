public class SerieDescendente {
    public static void main(String[] args) {
        int numero = 204;
        do {
            numero = numero - 3;
            System.out.println("El número es: " + numero);
        }while(numero > 0);
    }
}