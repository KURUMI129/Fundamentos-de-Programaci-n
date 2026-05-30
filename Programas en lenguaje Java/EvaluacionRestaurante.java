import java.util.Scanner;
public class EvaluacionRestaurante {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[][] calificaciones = new int[10][4];
        double[] promedio = new double[4];
        String[] clientes = {"Toño", "Luis", "Karol", "Ana", "Jesus", "Luisa", "Cecy", "Lalito", "Beto", "Aaron"};
        String[] aspectos = {"Atención", "Calidad", "Precio", "Ambiente"};
        int suma, pos = 0;
        double promedioM = 0.0;
        System.out.println("--- ENCUESTA DE SATISFACCIÓN ---");
        //Leer las calificaciones de los clientes
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 4; j++) {
                do {
                    System.out.print(clientes[i] + ", dame la calificación del aspecto '" + aspectos[j] + "' (1-10): ");
                    calificaciones[i][j] = leer.nextInt();
                } while (calificaciones[i][j] < 1 || calificaciones[i][j] > 10);
            }
        }
        //Calcular el promedio de cada uno de los aspectos
        for (int j = 0; j < 4; j++) {
            suma = 0;
            for (int i = 0; i < 10; i++) {
                suma = suma + calificaciones[i][j];
            }
            promedio[j] = suma / 10.0;
        }
        //Determinar el aspecto mejor calificado
        for (int j = 0; j < 4; j++) {
            if (promedio[j] > promedioM) {
                promedioM = promedio[j];
                pos = j;
            }
        }
        //Imprimir la tabla de calificaciones con formato alineado
        System.out.println("\n--- TABLA DE CALIFICACIONES ---");
        System.out.printf("%-10s", "Cliente");
        for (int j = 0; j < 4; j++) {
            System.out.printf("%-15s", aspectos[j]);
        }
        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.printf("%-10s", clientes[i]);
            for(int j = 0; j < 4; j++) {
                System.out.printf("%-15d", calificaciones[i][j]);
            }
            System.out.println();
        }
        //Imprimir promedio de aspectos
        System.out.println("\n--- PROMEDIO DE ASPECTOS ---");
        for (int j = 0; j < 4; j++) {
            System.out.printf("%-15s", aspectos[j]);
        }
        System.out.println();
        for (int j = 0; j < 4; j++) {
            System.out.printf("%-15.1f", promedio[j]);
        }
        System.out.println();
        //Mejor aspecto calificado
        System.out.println("\n> El mejor aspecto calificado es: " + aspectos[pos] + " (Promedio: " + promedioM + ")");
        leer.close();
    }
}