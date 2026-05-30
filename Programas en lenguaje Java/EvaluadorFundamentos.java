import java.util.Scanner;
public class EvaluadorFundamentos {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int numAlumnos = 10;
        int numUnidades = 5;
        int[][] matriz = new int[numAlumnos][numUnidades];
        int[] segundasOportunidades = new int[numAlumnos];
        double[] promedios = new double[numAlumnos];
        int totalAprobados = 0, aprobados, totalReprobados = 0, suma, alumnoMaxPromedio = -1;
        double promedio, maxPromedio = 0;
        System.out.println("--- REGISTRO DE CALIFICACIONES: FUNDAMENTOS DE PROGRAMACIÓN ---");
        for (int i = 0; i < numAlumnos; i++) {
            aprobados = 0;
            suma = 0;
            for (int j = 0; j < numUnidades; j++) {
                System.out.print("Alumno " + (i + 1) + " - Ingrese su calificación de la unidad " + (j + 1) + ": ");
                matriz[i][j] = leer.nextInt();
                if (matriz[i][j] >= 70) {
                    aprobados++;
                } else {
                    segundasOportunidades[i]++;
                }
                suma = suma + matriz[i][j];
            }
            if (aprobados == numUnidades) {
                totalAprobados++;
                promedio = (double) suma / numUnidades;
                promedios[i] = promedio;
                if (promedio > maxPromedio) {
                    maxPromedio = promedio;
                    alumnoMaxPromedio = i + 1;
                }
            } else {
                totalReprobados++;
            }
        }
        System.out.println("\n--- REPORTE FINAL ---");
        System.out.println("Cantidad de alumnos que pasaron la materia: " + totalAprobados);
        System.out.println("Cantidad de alumnos que presentarán segundas oportunidades: " + totalReprobados);
        System.out.println("\n--- DETALLE DE SEGUNDAS OPORTUNIDADES ---");
        for (int i = 0; i < numAlumnos; i++) {
            if (segundasOportunidades[i] > 0) {
                System.out.println("El alumno " + (i + 1) + " presentará " + segundasOportunidades[i] + " segundas oportunidades.");
            }
        }
        System.out.println("\n--- PROMEDIOS DE APROBADOS ---");
        for (int i = 0; i < numAlumnos; i++) {
            if (promedios[i] > 0) {
                System.out.println("El alumno " + (i + 1) + " pasó la materia con un promedio de: " + promedios[i]);
            }
        }
        if (alumnoMaxPromedio != -1) {
            System.out.println("\n> ¡RECONOCIMIENTO! El alumno con el mayor promedio es el alumno " + alumnoMaxPromedio + " con: " + maxPromedio);
        }
        leer.close();
    }
}