import java.util.Scanner;
public class MainDivisor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Divisor divisor = new Divisor(); // Creamos un objeto Divisor

        try {
            // Pido al usuario los números
            System.out.print("Introduce el primer número: ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("Introduce el segundo número: ");
            int b = Integer.parseInt(sc.nextLine());

            // Intento dividir
            int resultado = divisor.dividir(a, b);

            // Si no hay error, se muestra el resultado
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            // Se ejecuta si se intenta dividir entre 0
            System.out.println("Excepción capturada: " + e.getMessage());

        } catch (NumberFormatException e) {
            // Se ejecuta si se mete letras en vez de números
            System.out.println("Error: Debes introducir un número entero.");
        }
        sc.close();
    }
}
