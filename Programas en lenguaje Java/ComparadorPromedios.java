import java.util.Scanner;
public class ComparadorPromedios {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int num1, num2, num3, res;
        System.out.println("Escribe un número");
        num1 = leer.nextInt();
        System.out.println("Escribe otro número");
        num2 = leer.nextInt();
        System.out.println("Escribe un último número");
        num3 = leer.nextInt();
        res = (num1 + num2 + num3)/3;
        System.out.println("Este es el promedio: " +res);
        if ((num1 > res) && (num2 > res))
        {
            System.out.println("El " +num1+ " y el " +num2+ " son mayores que el promedio");
        }
        else if ((num1 > res) && (num3 > res))
        {
            System.out.println("El " +num1+ " y el " +num3+ " son mayores que el promedio");
        }
        else if ((num2 > res) && (num3 > res))
        {
            System.out.println("El " +num2+ " y el " +num3+ " son mayores que el promedio");
        }
        else if ((num1 > res) && (num2 != res))
        {
            System.out.println("El " + num1 + " es mayor que el promedio");
        }
        else if ((num2 > res) && (num3 != res))
        {
            System.out.println("El " + num2 + " es mayor que el promedio");
        }
        else
        {
            System.out.println("El " + num3 + " es mayor que el promedio");
        }
        leer.close();
    }
}