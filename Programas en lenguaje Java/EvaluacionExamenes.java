import java.util.Scanner;
public class EvaluacionExamenes {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int calificacion, a = 1, b = 0, c = 0, d = 0, e = 0;
        do {
            System.out.println("Ingresa la calificación del examen del alumno " + a + ":");
            calificacion = leer.nextInt();
            if (calificacion < 50){
                b++;
            } else if ((calificacion >= 50) && (calificacion < 70)) {
                c++;
            } else if ((calificacion >= 70) && (calificacion < 80)) {
                d++;
            } else {
                e++;
            }
            a++;
        } while (a <= 20);
        System.out.println("\nCantidad de alumnos que sacaron menos de 50: " + b);
        System.out.println("Cantidad de alumnos que sacaron entre 50 y 69: " + c);
        System.out.println("Cantidad de alumnos que sacaron entre 70 y 79: " + d);
        System.out.println("Cantidad de alumnos que sacaron 80 o más: " + e);
        leer.close();
    }
}