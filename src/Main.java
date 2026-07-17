import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {

        //Ejercicio > programa que imprima todos los pares que hay entre 0 y un cierto numero
        //Validacion > (1) El dato ingresado debe ser un entero. >try/catch
        //             (2) El numero ingresado debe ser positivo > if/else
        //             (3) El programa debe insistir con la solicitud hasta obtener lo que necesita > while

        int numero;

        while (true) {
            try {
                System.out.print("Ingrese un entero positivo: ");
                numero = Integer.parseInt(entrada.readLine());
                if (numero < 0) System.out.println("El entero ingresado no es positivo.\n");
                else break;
            } catch (NumberFormatException e) {
                System.out.println("El dato ingresado no es un entero válido.");
                System.out.println(e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("Se dio un error inesperado");
            }
        }

        for (int c = 0; c <= numero; c++) if (c % 2 == 0) System.out.print(c + " ");
    }

    public static int factorial(int n) {
        if (n == 1) return 1;
        return n * factorial(n - 1);
    }
}