import java.util.Scanner;

public class kata_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int totalCuenta;
        int porcentajePropina;
        int totalPagar;

        System.out.println("Por favor digite el total de la cuenta");
        totalCuenta = scanner.nextInt();

        System.out.println("Por favor digite el porcentaje de propina");
        porcentajePropina = scanner.nextInt();

        totalPagar = totalCuenta + (totalCuenta * porcentajePropina / 100);

        /* if (porcentajePropina >= 5 && porcentajePropina <= 30) {
            System.out.println("Ponga más propina, pobre");
        } */

        if (porcentajePropina < 5) {
            System.out.println("Total cuenta es: " + totalCuenta);
            System.out.println("Su propina es: " + porcentajePropina + "%");
            System.out.println("Total a pagar: " + totalPagar);
            System.out.println("Pobre, dé más propina xfa");
        } else if (porcentajePropina > 30) {
            System.out.println("Total cuenta es: " + totalCuenta);
            System.out.println("Su propina es: " + porcentajePropina + "%");
            System.out.println("Total a pagar: " + totalPagar);
            System.out.println("ush, mi perro, tiene las luks");
        } else {
            System.out.println("Total cuenta es: " + totalCuenta);
            System.out.println("Su propina es del: " + porcentajePropina + "%");
            System.out.println("Total a pagar: " + totalPagar);
        }
    }
}
