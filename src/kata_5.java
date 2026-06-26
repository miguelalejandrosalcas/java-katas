
import java.util.Scanner;

public class kata_5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcion = 0;
        int total = 0;

        System.out.println("--- Menú Cafetería ---");

        while (opcion != 6) {
            System.out.println("1. Café ($4000)");
            System.out.println("2. Muffin ($3500)");
            System.out.println("3. Sandwich ($7500)");
            System.out.println("4. Jugo ($5000)");
            System.out.println("5. Té ($3000)");
            System.out.println("6. Salir");
            System.out.print("Ingrese una opcion: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    total += 4000;
                    System.out.println("Producto agregado: Café ($4000)");
                }
                case 2 -> {
                    total += 3500;
                    System.out.println("Producto agregado: Muffin ($3500)");
                }
                case 3 -> {
                    total += 7500;
                    System.out.println("Producto agregado: Sandwich ($7500)");
                }
                case 4 -> {
                    total += 5000;
                    System.out.println("Producto agregado: Jugo ($5000)");
                }
                case 5 -> {
                    total += 3000;
                    System.out.println("Producto agregado: Té ($3000)");
                }
                case 6 -> {
                    System.out.println("Saliendo del menu...");
                }
                default -> {
                    System.out.println("Opcion invalida, por favor intenta nuevamente.");
                }
            }
        }

        System.out.println("Total del pedido: $" + total);

        scanner.close();
    }
}