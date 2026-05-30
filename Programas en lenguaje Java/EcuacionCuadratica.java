import java.util.Scanner;
public class EcuacionCuadratica {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        int a, b, c, res;
        int x1 = 0, x2 = 0;
        do
        {
            System.out.println("Ingresa el valor de A");
            a = leer.nextInt();
            if (a == 0)
            {
                System.out.println("No puede valer 0");
            }
        }while(a == 0);
        System.out.println("Ingresa el valor de B");
        b = leer.nextInt();
        System.out.println("Ingresa el valor de C");
        c = leer.nextInt();
        res = (int) (Math.pow(b,2)-4*a*c);
        if(res < 0)
        {
            System.out.println("No se puede realizar porque la raíz es negativa :c");
        }
        else
        {
            x1 = (int) ((-b + Math.sqrt(res)) / (2 * a));
            x2 = (int) ((-b - Math.sqrt(res)) / (2 * a));
            System.out.println("El valor de x1 es: " + x1);
            System.out.println("El valor de x2 es: " + x2);
        }
        leer.close();
    }
}