import java.util.Scanner;
public class CalculadoraCilindro {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
                float r, h, area,volumen;
                System.out.println("Introduce la altura del cilindro");
                h = leer.nextFloat();
                System.out.println("Introduce el valor de radio");
                r = leer.nextFloat();
                volumen = (float) (Math.PI * Math.pow(r,2) * h);
                area = (float) (2 * Math.PI * r * h + 2 * Math.PI * Math.pow(r,2));
                System.out.println("El cálculo del volumen es: " +volumen);
                System.out.println("El cálculo del área es: " +area);
                leer.close();
    }
}