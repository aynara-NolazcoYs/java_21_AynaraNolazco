public class OperacionConConstructor {
    // Atributos
    double numero1;
    double numero2;

    // Constructor
    public OperacionConConstructor(double numero1, double numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    // Método
    public double sumar() {
        return numero1 + numero2;
    }
}

