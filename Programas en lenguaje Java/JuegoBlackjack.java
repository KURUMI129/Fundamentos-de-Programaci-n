import java.util.Scanner;
import java.util.Random;
public class JuegoBlackjack {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Random rand = new Random();
        int totalJugador = 0, respuesta = 1, carta,totalComputadora = 0;
        while (respuesta == 1) {
            carta = rand.nextInt(13) + 1;
            if(carta > 10){
                carta = 10;
            }
            totalJugador = totalJugador + carta;
            System.out.println("Tu carta es: " + carta);
            System.out.println("Tu total es: " + totalJugador);
            if(totalJugador > 21){
                System.out.println("Te has pasado de 21, pierdes.");
                leer.close();
                return;
            }
            System.out.println("¿Quieres otra carta? (1=Sí/0=No)");
            respuesta = leer.nextInt();
        }
        while (totalComputadora < 17) {
            carta = rand.nextInt(13) + 1;
            if(carta > 10){
                carta = 10;
            }
            totalComputadora = totalComputadora + carta;
            System.out.println("La carta de la computadora es: " + carta);
            System.out.println("El total de la computadora es: " + totalComputadora);
            if(totalComputadora > 21){
                System.out.println("La computadora se ha pasado de 21, tú ganas.");
                leer.close();
                return;
            }
        }
        if(totalComputadora > totalJugador){
            System.out.println("La computadora gana.");
        } else if (totalComputadora == totalJugador){
            System.out.println("Es un empate.");
        } else {
            System.out.println("Tú ganas.");
        }
        leer.close();
    }
}