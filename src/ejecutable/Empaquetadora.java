package ejecutable;
import java.util.Scanner;

public class Empaquetadora {
    private Scanner sc = new Scanner(System.in);

    public void empaquetar(String tipo, int cantidad) {
        Producto[] paquete = new Producto[cantidad];
        int contador = 0;
        String respuesta;

        do {
            contador = 0;
            System.out.println("Empaquetando " + tipo + "...");
            for (int i = 0; i < paquete.length; i++) {
                paquete[i] = new Producto(tipo + " " + (i+1), tipo);
                contador++;
                System.out.println("Se agregó: " + paquete[i]);
            }
            System.out.println("Paquete lleno con " + contador + " " + tipo + "");

            System.out.print("Desea llenar otro paquete de " + tipo + "? (s/n): ");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("s"));
    }
}