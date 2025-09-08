package ejecutable;
import java.util.Scanner;

public class Ejecutable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Empaquetadora empaquetadora = new Empaquetadora();
        int opcion;

        do {
            System.out.println("==== MÁQUINA EMPAQUETADORA ====");
            System.out.println("1. Empaquetar cerveza (6 por paquete)");
            System.out.println("2. Empaquetar dulces (10 por paquete)");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    empaquetadora.empaquetar("Cerveza", 6);
                    break;
                case 2:
                    empaquetadora.empaquetar("Dulce", 10);
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 3);

        sc.close();
    }
}