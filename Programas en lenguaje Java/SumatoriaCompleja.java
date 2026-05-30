import java.util.Scanner;
public class SumatoriaCompleja {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n = 0, i = 1;
        double res, sum = 0;
        while (n < 1) {
            System.out.println("Escribe un número");
            n = leer.nextInt();
            if (n < 1) {
                System.out.println("No puedes ingresar un número menor a 1");
            }
        }
        while(i <= n){
            if(i == 1){
                res = 10;
            } else {
                res = Math.sqrt((double) 7/5 * Math.pow(i,2))/Math.sqrt(Math.pow(i,5) - Math.pow(i,2)) + 10;
            }
            System.out.println(res);
            sum += res;
            i++;
        }
        System.out.println("La sumatoria es: " + sum);
        leer.close();
    }
}