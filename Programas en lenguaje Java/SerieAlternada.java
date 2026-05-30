import java.util.Scanner;
public class SerieAlternada {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int num, num2, serie, sum;
        System.out.println("Escribe un número mayor o igual a 1: ");
        num = leer.nextInt();
        while (num < 1) {
            System.out.println("No puedes ingresar un número menor a 1");
            System.out.print("Escribe un número mayor o igual a 1:");

            num = leer.nextInt();
        }
        serie = 1;
        num2 = 21;
        sum = num2;
        System.out.print("Serie: " + num2);
        while(serie < num){
            num2++;
            if(serie % 2 == 0){
                sum = sum + num2;
                System.out.print(" + " + num2);
            } else {
                sum = sum - num2;
                System.out.print(" - " + num2);
            }
            serie++;
        }
        System.out.println(" = " + sum);
        leer.close();
    }
}