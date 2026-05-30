public class ProyeccionSalarial {
    public static void main(String[] args) {
        int a = 1;
        long sueldo = 100, sueldo2 = 0;
        do {
            System.out.println(a + "° semana el sueldo será: $" + sueldo);
            sueldo2 = sueldo2 + sueldo;
            sueldo = sueldo * 3;
            a++;
        } while (a <= 20);
        System.out.println("\nEsta es la cantidad total de salario por 20 semanas: $" + sueldo2);
    }
}