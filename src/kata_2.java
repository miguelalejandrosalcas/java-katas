import java.util.Scanner;

public class kata_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nombreBebida;
        int temperatura;

        System.out.println("Ingrese el nombre de la bebida por favor: ");
        nombreBebida = scanner.nextLine();
        System.out.println("Por favor ingrese la temperatura de la bebida: ");
        temperatura = scanner.nextInt();

        if (temperatura < 30) {
            System.out.println("La bebida " + nombreBebida + " está fría como una pola");
            System.out.println("Tiene una temperatura de " + temperatura +"°");
        } else if (temperatura > 60) {
            System.out.println("La bebida " + nombreBebida + " está muy caliente como el sol");
            System.out.println("Tiene una temperatura de " + temperatura +"°");
        } else {
            System.out.println("La bebida " + nombreBebida + " está a una temperatura templada como Sasaima");
            System.out.println("Tiene una temperatura de " + temperatura +"°");
        }
    }
}