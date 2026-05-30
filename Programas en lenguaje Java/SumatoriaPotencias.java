import java.util.Scanner;
public class SumatoriaPotencias{
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n = 0, i = 0, res, res2 = 0;
        while (n < 1) {
            System.out.println("Ingresa un número");
            n = leer.nextInt();
            if (n < 1){
                System.out.println("No puedes ingresar un número menor a 1");
                System.out.println("Escribe de nuevo el número");
                n = leer.nextInt();
            }
        }
        while (i < 1) {
            System.out.println("Ahora ingresa cuántas veces se elevará el número");
            i = leer.nextInt();
            if (i < 1) {
                System.out.println("No puedes ingresar un número menor a 1");
                System.out.println("Escribe de nuevo el número");
                i = leer.nextInt();
            }
        }
        for (int a = 2; a <= i + 1; a++){
            res = (int) Math.pow(n,a);
            res2 = res + res2;
            System.out.println(res);
        }
        System.out.println("Este es el total: " +res2);
        leer.close();
    }
}