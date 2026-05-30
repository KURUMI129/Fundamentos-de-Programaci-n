import java.util.Scanner;
public class EstadisticasCalificaciones {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int a = 1;
        int b, c = 0, d = 0;
        int res, res1;
        do {
            System.out.println("Escribe la calificación del " + a +  "° alumno:");
            b = leer.nextInt();
            a++;
            if (b >= 70){
                c++;
            }
            else{
                d++;
            }
        } while (a <= 10);
        res = (100/10)*c;
        res1 = (100/10)*d;
        System.out.println("Cantidad de alumnos aprobados: " + c);
        System.out.println("Cantidad de alumnos reprobados: " + d);
        System.out.println("El porcentaje de alumnos aprobados es: " + res + "%");
        System.out.println("El porcentaje de alumnos reprobados es: " + res1 + "%");
        leer.close();
    }
}