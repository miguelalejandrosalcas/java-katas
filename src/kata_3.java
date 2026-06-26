import java.util.Scanner;

public class kata_3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int valorProducto ;
        int subTotal = 0;
        int totalCompra;
        int iva = 19;
        int descuento = 10;


        do  {
            System.out.println("Ingrese el valor del producto por favor: ");
            valorProducto = scanner.nextInt();
            System.out.println("Sí desea salir por favor digite 0");
            if (valorProducto > 0) {
                subTotal += valorProducto;
            }

        } while (valorProducto != 0);

        totalCompra = subTotal + (subTotal * iva / 100);

        if (totalCompra > 50000) {
            System.out.println("El valor de la compra es: " + "$ " + subTotal);
            System.out.println("El IVA del " + iva + "%: " + "$ " + subTotal * iva / 100);
            System.out.println("Tiene un descuento de 10%: " + "$ " + totalCompra * descuento / 100);
            totalCompra = totalCompra - (totalCompra * descuento / 100);
            System.out.println("El total de la compra es: " + "$ " + totalCompra);
        } else {
            System.out.println("El subtotal de la compra es: " + "$ " + subTotal);
            System.out.println("El IVA del " + iva + "%");
            System.out.println("El total de la compra es: " + "$ " + totalCompra);
        }
    }
}
