import java.util.*;
public class SistemaVotacion {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int cand, a = 0, b = 0, c = 0, d = 0, e = 0, f = 0;
        do {
            System.out.println("Escribe 1 para Karol, 2 para Said, 3 Layla, 4 Carmen, 5 Carlos");
            cand = leer.nextInt();
            if (cand == 1){
                b++;
            }
            else if(cand == 2){
                c++;
            } else if (cand == 3) {
                d++;
            } else if (cand == 4) {
                e++;
            } else {
                f++;
            }
            a++;
        } while (a < 100);
        if ((((b > c) && (b > d) && (b > e) && (b > f)))){
            System.out.println("Karol ganó con: " + b + " votos");
        } else if ((((c > b) && (c > d) && (c > e) && (c > f)))) {
            System.out.println("Said ganó con: " + c + " votos");
        } else if ((((d > b) && (d > c) && (d > e) && (d > f)))) {
            System.out.println("Layla ganó con: " + d + " votos");
        } else if ((((e > b) && (e > c) && (e > d) && (e > f)))) {
            System.out.println("Carmen ganó con: " + e + " votos");
        } else {
            System.out.println("Carlos ganó con: " + f + " votos");
        }
        leer.close();
    }
}