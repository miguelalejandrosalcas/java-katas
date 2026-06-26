import java.util.Scanner;

public class kata_7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int FacturaTotal = 0;
        char continuar;

        do {
            System.out.println("Ingresa el precio del producto");
            int precio = scanner.nextInt();

            System.out.println("Ingresa la cantidad");
            int cantidad = scanner.nextInt();

            int subtotal = precio * cantidad;
            int porcentajeDescuento = 0;

            if (cantidad >= 3 && cantidad <= 5) {
                porcentajeDescuento = 5;
            } else if (cantidad >= 6 && cantidad <= 10) {
                porcentajeDescuento = 10;
            } else if (cantidad >= 11) {
                porcentajeDescuento = 15;
            }

            int descuentoAplicado = subtotal * porcentajeDescuento / 100;
            int subtotalDescuento = subtotal - descuentoAplicado;
            int iva = subtotalDescuento * 19;
            int totalProducto = subtotalDescuento + iva;

            FacturaTotal += totalProducto;

            System.out.println("SUbtotal: " + subtotal);
            System.out.println("Descuento: " + descuentoAplicado);
            System.out.println("IVA (19%)" + iva);
            System.out.println("Total de este producto:" + totalProducto);

            System.out.println();
            System.out.println("Agregar otro producto? (S/N): ");
            System.out.println();

            continuar = scanner.next().toUpperCase().charAt(0);

        } while (continuar == 'S');

        System.out.println();
        System.out.println("Factura Final");
        System.out.println();
        System.out.println("Total de la ccompra:" + FacturaTotal);
    }
}


