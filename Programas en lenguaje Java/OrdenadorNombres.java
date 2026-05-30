public class OrdenadorNombres {
    public static void main(String[] args) {
        String[] nombres = {"Karol", "Jesús", "Diego", "Javier", "Pedro", "Luis", "Miguel", "Levi", "Layla", "Juan", "Pablo", "Said", "Giovanni", "Carmen", "Carlos", "Maria", "Lourdes", "Lalo", "Eduardo", "Aaron"};
        boolean ordenado = true;
        System.out.println("--- VERIFICADOR DE ORDEN ALFABÉTICO ---");
        for (int i = 0; i < nombres.length - 1; i++) {
            if (nombres[i].compareToIgnoreCase(nombres[i + 1]) > 0) {
                ordenado = false;
                break;
            }
        }
        System.out.println("\n--- RESULTADO ---");
        if (ordenado) {
            System.out.println("Los nombres están ordenados alfabéticamente.");
        } else {
            System.out.println("Los nombres NO están ordenados alfabéticamente.");
        }
    }
}