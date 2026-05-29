
public class Suscripcion {
    private String tipo;
    private double costo;
    private int periodicidadPago;

    //Constructor
    public Suscripcion(String tipo, double costo, int periodicidadPago) {
        this.tipo = tipo;
        this.costo = costo;
        this.periodicidadPago = periodicidadPago;
    }
    //getter
    public String getTipo() {
        return tipo;
    }

    public double getCosto() {
        return costo;
    }

    public int getPeriodicidadPago() {
        return periodicidadPago;
    }
    //setter

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public void setPeriodicidadPago(int periodicidadPago) {
        this.periodicidadPago = periodicidadPago;
    }
    //toString

    @Override
    public String toString() {
        return "Suscripcion" +
                "\nTipo: " + tipo +
                "\nCosto: " + costo +
                "\nPeriodicidad de pago: "
                + periodicidadPago;
    }
    //Equals
    public boolean equals(Suscripcion suscripcion){
        return tipo.equals(suscripcion.tipo)
                && costo == suscripcion.costo && periodicidadPago==suscripcion.periodicidadPago;
    }

}

