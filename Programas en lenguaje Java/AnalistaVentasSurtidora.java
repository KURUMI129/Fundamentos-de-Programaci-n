import java.util.Scanner;
public class AnalistaVentasSurtidora {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int numSucursales = 7;
        int numMeses = 6;
        int[][] sucursal = new int[numSucursales][numMeses];
        long suma;
        long[] vectorSucursal = new long[numSucursales];
        long[] vectorMes = new long[numMeses];
        System.out.println("--- REGISTRO DE VENTAS 'LA SURTIDORA' ---");
        for (int s = 0; s < numSucursales; s++) {
            for (int m = 0; m < numMeses; m++) {
                System.out.print("Introduce la venta de la sucursal " + (s + 1) + " en el mes " + (m + 1) + ": $");
                sucursal[s][m] = leer.nextInt();
            }
        }
        // Sumatorias por Sucursal
        for (int s = 0; s < numSucursales; s++) {
            suma = 0;
            for (int m = 0; m < numMeses; m++) {
                suma = suma + sucursal[s][m];
            }
            vectorSucursal[s] = suma;
        }
        System.out.println("\n--- TOTALES POR SUCURSAL ---");
        for (int s = 0; s < numSucursales; s++) {
            System.out.println("El total de ventas de la sucursal " + (s + 1) + " es: $" + vectorSucursal[s]);
        }
        // Sumatorias por Mes
        for (int m = 0; m < numMeses; m++) {
            suma = 0;
            for (int s = 0; s < numSucursales; s++) {
                suma = suma + sucursal[s][m];
            }
            vectorMes[m] = suma;
        }
        System.out.println("\n--- TOTALES POR MES ---");
        for (int m = 0; m < numMeses; m++) {
            System.out.println("El total por el mes " + (m + 1) + " es: $" + vectorMes[m]);
        }
        System.out.println("\n--- REPORTE DE EXTREMOS ---");
        long maxVentas = vectorSucursal[0], minVentas = vectorSucursal[0];
        int sucursalMax = 1, sucursalMin = 1;
        for (int s = 1; s < numSucursales; s++) {
            if (vectorSucursal[s] > maxVentas) {
                maxVentas = vectorSucursal[s];
                sucursalMax = s + 1;
            }
            if (vectorSucursal[s] < minVentas) {
                minVentas = vectorSucursal[s];
                sucursalMin = s + 1;
            }
        }
        System.out.println("La sucursal con las mayores ventas es la sucursal " + sucursalMax + " con un total de ventas de: $" + maxVentas);
        System.out.println("La sucursal con las menores ventas es la sucursal " + sucursalMin + " con un total de ventas de: $" + minVentas);
        long maxVentasMes = vectorMes[0], minVentasMes = vectorMes[0];
        int mesMax = 1, mesMin = 1;
        for (int m = 1; m < numMeses; m++) {
            if (vectorMes[m] > maxVentasMes) {
                maxVentasMes = vectorMes[m];
                mesMax = m + 1;
            }
            if (vectorMes[m] < minVentasMes) {
                minVentasMes = vectorMes[m];
                mesMin = m + 1;
            }
        }
        System.out.println("El mes con las mayores ventas es el " + mesMax + " con un total de: $" + maxVentasMes);
        System.out.println("El mes con las menores ventas es el " + mesMin + " con un total de: $" + minVentasMes);
        System.out.println("\n--- ANÁLISIS DE RENDIMIENTO GLOBAL ---");
        // Calcular el promedio de ventas
        long totalVentas = 0;
        for (int s = 0; s < numSucursales; s++) {
            totalVentas += vectorSucursal[s];
        }
        double promedioVentas = (double) totalVentas / numSucursales;
        System.out.println("El promedio global de ventas por sucursal es: $" + String.format("%.2f", promedioVentas));
        // Encontrar las sucursales con ventas mayores y menores que el promedio
        System.out.println("\nLas sucursales con ventas MAYORES que el promedio son:");
        for (int s = 0; s < numSucursales; s++) {
            if (vectorSucursal[s] > promedioVentas) {
                System.out.println("- Sucursal " + (s + 1));
            }
        }
        System.out.println("\nLas sucursales con ventas MENORES que el promedio son:");
        for (int s = 0; s < numSucursales; s++) {
            if (vectorSucursal[s] < promedioVentas) {
                System.out.println("- Sucursal " + (s + 1));
            }
        }
        leer.close();
    }
}