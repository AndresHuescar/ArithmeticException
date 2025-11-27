// Clase que contiene un metodo para dividir dos números
public class Divisor {

    // Metodo dividir
    public int dividir(int a, int b) {

        // Si b es 0, Java lanza una ArithmeticException automáticamente,
        // pero puedo lanzar una manualmente para dar un mensaje personalizado
        if (b == 0) {
            throw new ArithmeticException("Error: No se puede dividir entre 0");
        }

        return a / b;
    }
}
