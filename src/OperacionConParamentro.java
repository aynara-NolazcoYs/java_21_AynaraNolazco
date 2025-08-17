public class OperacionConParamentro {
    // Atributos
    double resultado;

    // Métodos con parámetros
    public void multiplicar(double a, double b) {
        resultado = a * b;
    }

    public void dividir(double a, double b) {
        if (b != 0) {
            resultado = a / b;
        } else {
            resultado = 0; // evita división por cero
        }
    }

    public double getResultado() {
        return resultado;
    }
}

