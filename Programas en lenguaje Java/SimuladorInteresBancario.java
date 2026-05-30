import java.util.Scanner;
public class SimuladorInteresBancario
{
    public static void main(String[] args)
    {
        Scanner leer = new Scanner(System.in);
        int C, Ctotal, n;
        double i;
        do
        {
            System.out.println("Ingrese la cantidad de dinero a guardar");
            C = leer.nextInt();
            if (C <= 0)
            {
                System.out.println("La cantidad de dinero a ingresar no puede ser con un valor negativo o 0");
            }
        }while(C <= 0);
        System.out.println("Ahora ingrese los años que lo dejará guardado");
        n = leer.nextInt();
        do
        {
            System.out.println("Por último ingrese la tasa de interés del banco");
            i = leer.nextDouble();
            if ((i <= 0) || (i > 100))
            {
                System.out.println("La tasa de interés no puede ser menor a 0 ni mayor a 100");
            }
        }while((i <= 0) || (i > 100));
        Ctotal = (int) (C * Math.pow(1 + i / 100.0, n));
        System.out.println("La cantidad de dinero que obtendrá en " + n + " años será: " + Ctotal);
        leer.close();
    }
}