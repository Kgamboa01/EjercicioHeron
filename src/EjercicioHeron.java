import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


 //Excepción personalizada:
class TrianguloException extends Exception {
    public TrianguloException(String mensaje) {
        super(mensaje);
    }
}

class Triangulo {
    private double ladoA;
    private double ladoB;
    private double ladoC;

    public Triangulo(double ladoA, double ladoB, double ladoC) throws TrianguloException {
        validarLados(ladoA, ladoB, ladoC);
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    private void validarLados(double a, double b, double c) throws TrianguloException {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new TrianguloException("Las medidas de los lados deben ser mayores que cero.");
        }
        if (a >= b + c || b >= a + c || c >= a + b) {
            throw new TrianguloException(
                    "Las medidas ingresadas (" + a + ", " + b + ", " + c + ") no forman un triángulo válido: " +
                            "un lado es mayor o igual a la suma de los otros dos."
            );
        }
    }

    public double calcularArea() throws TrianguloException {
        validarLados(ladoA, ladoB, ladoC);

        double s = (ladoA + ladoB + ladoC) / 2.0;
        double terminoInterno = s * (s - ladoA) * (s - ladoB) * (s - ladoC);

        if (terminoInterno <= 0) {
            throw new TrianguloException(
                    "No fue posible calcular un área válida: el término dentro de la raíz no es positivo."
            );
        }

        return Math.sqrt(terminoInterno);
    }
}

public class EjercicioHeron {

    public static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {

        // Ejercicio > calcular el área de un triángulo con la fórmula de Herón
        // Validacion > (1) Cada dato ingresado debe ser un número real       > try/catch
        //              (2) Cada medida debe ser positiva                    > if/else
        //              (3) El programa debe insistir con cada solicitud     > while
        //              (4) Las medidas deben cumplir la restricción geométrica
        //                  (ningún lado >= suma de los otros dos)           > excepción personalizada

        double ladoA = pedirLado("A");
        double ladoB = pedirLado("B");
        double ladoC = pedirLado("C");

        try {
            Triangulo triangulo = new Triangulo(ladoA, ladoB, ladoC);
            double area = triangulo.calcularArea();
            System.out.printf("%nEl área del triángulo es: %.4f%n", area);
        } catch (TrianguloException e) {
            System.out.println("\nNo se pudo calcular el área: " + e.getMessage());
        }
    }

    public static double pedirLado(String etiqueta) throws IOException {
        double valor;

        while (true) {
            try {
                System.out.print("Ingrese la medida del lado " + etiqueta + ": ");
                valor = Double.parseDouble(entrada.readLine());
                if (valor <= 0) {
                    System.out.println("La medida debe ser un número positivo.\n");
                } else {
                    return valor;
                }
            } catch (NumberFormatException e) {
                System.out.println("El dato ingresado no es un número válido.");
                System.out.println(e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("Se dio un error inesperado\n");
            }
        }
    }
}