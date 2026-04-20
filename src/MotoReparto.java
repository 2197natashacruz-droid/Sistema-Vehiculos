// MotoReparto.java — Herencia + polimorfismo
public class MotoReparto extends Vehiculo {

    private boolean tieneCajaTermica;

    public MotoReparto(String patente, String marca, String modelo,
                       double capacidadCarga, boolean tieneCajaTermica) {
        super(patente, marca, modelo, capacidadCarga);
        this.tieneCajaTermica = tieneCajaTermica;
    }

    public boolean isTieneCajaTermica() { return tieneCajaTermica; }

    public void setTieneCajaTermica(boolean tieneCajaTermica) {
        this.tieneCajaTermica = tieneCajaTermica;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("--- MOTO DE REPARTO ---");
        System.out.println("  Patente    : " + getPatente());
        System.out.println("  Marca      : " + getMarca());
        System.out.println("  Modelo     : " + getModelo());
        System.out.println("  Capacidad  : " + getCapacidadCarga() + " kg");
        System.out.println("  Caja térmica: " + (tieneCajaTermica ? "Sí" : "No"));
        System.out.println("  Disponible  : " + (isDisponible() ? "Sí" : "No"));
    }

    @Override
    public double calcularConsumoEstimado() {
        return tieneCajaTermica ? 4.5 : 3.0;
    }

    @Override
    public String getTipo() { return "MotoReparto"; }
}
