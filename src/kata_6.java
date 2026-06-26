import java.util.Scanner;

public class kata_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /* int hora = 0;
        int salir = -1;
        int horaPico = 0;
        int numClientesXHora = 0;
        int numClientesXHoraAux = 0;
        int contadorHora = 0;
        int totalClientes;
        float promedio;
        int maxClientes = -1;
        */

        int hora = 0;
        int numClientesXHora = 0;
        int numClientesXHoraAux = 0;
        int contadorHora = 0;
        int maxClientes = -1;
        int horaPico = 0;
        double promedio;


        while (hora != -1) {

            System.out.println("Ingrese la hora (0h - 23h), -1 para finalizar: ");
            hora = scanner.nextInt();

            if (hora >= 0 && hora <= 23) {

                contadorHora++;
                System.out.println("Ingresa el número de clientes que hubo en esa hora: ");
                numClientesXHora = scanner.nextInt();
                numClientesXHoraAux = numClientesXHoraAux + numClientesXHora;

                if (numClientesXHora > maxClientes) {
                    maxClientes = numClientesXHora;
                    horaPico = hora;
                }

            } else if (hora == -1){
                System.out.println("Finalizó el programa.");
                break;
            } else {
                System.out.println("Intente de nuevo");
            }

        }



        /* while (hora != -1) {
            System.out.println("Ingresa la hora (0h-23h), Digita -1 para salir");
            hora = scanner.nextInt();
            System.out.println(hora);
            if (hora >= 0 && hora <= 23) {
                contadorHora++;
                System.out.println("Ingresa el número de clientes que hubo en esa hora: ");
                numClientesXHora = scanner.nextInt();
                numClientesXHoraAux += numClientesXHora;
            } else if (hora == -1) {
                System.out.println("Fin del programa.");
                break;
            } else {
                System.out.println("Vuelve a intentarlo.");
            }
        } */


        if (contadorHora > 0) {
            System.out.println("Total de clientes atendidos: " + numClientesXHoraAux);
            promedio = (double) numClientesXHoraAux / contadorHora;
            System.out.println("Promedio de clientes por hora: " + promedio);
            System.out.println("Hora con más clientes: " + horaPico + " (" + maxClientes + " clientes)");
        }
            //System.out.println("Gracias por visitarnos. :D");
    }
}
