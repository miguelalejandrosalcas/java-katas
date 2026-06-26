import java.util.Scanner;

public class kata_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Ingresa el día (1=Lunes, 7=Domingo): ");
        int dia = scanner.nextInt();

        System.out.println("Ingresar la hora (0-23)");
        int hora = scanner.nextInt();

        switch (dia){
            case 1:case 2:case 3:case 4:case 5:
                if(hora >=6 && hora < 20) {
                    System.out.println("Cafeteria abierta");
                } else {
                    System.out.println("Cerrado. Horario  de Lunes a Viernes 6 AM - 8 PM");
                }
                break;
            case 6:
                if(hora >= 7 && hora <14){
                    System.out.println("Cafeteria Abierta");
                } else {
                    System.out.println("Cerrado. Horario de sabado 7AM - 2PM");
                }
                break;

            case 7:
                System.out.println("Cerrado (Domingos no abierto)");
                break;

            default:
                System.out.println("Día inválida. Debe ingresar un número del 1 al 7.");
                break;
        }
    }
}