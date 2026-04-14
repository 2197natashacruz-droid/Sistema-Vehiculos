// Furgon.java — Herencia + polimorfismo
public class Furgon extends Vehiculo {

    private double volumenInterior;

    public Furgon(String patente, String marca, String modelo,
                  double capacidadCarga, double volumenInterior) {
        super(patente, marca, modelo, capacidadCarga);
        setVolumenInterior(volumenInterior);
    }

    public double getVolumenInterior() { return volumenInterior; }

    public void setVolumenInterior(double volumenInterior) {
        if (volumenInterior <= 0)
            throw new IllegalArgumentException("El volumen interior debe ser positivo.");
        this.volumenInterior = volumenInterior;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("--- FURGON ---");
        System.out.println("  Patente   : " + getPatente());
        System.out.println("  Marca     : " + getMarca());
        System.out.println("  Modelo    : " + getModelo());
        System.out.println("  Capacidad : " + getCapacidadCarga() + " Kg");
        System.out.println("  Volumen   : " + volumenInterior + " m³");
        System.out.println("  Disponible: " + (isDisponible() ? "Sí" : "No"));
    }

    @Override
    public double calcularConsumoEstimado() {
        return 12.0 + (volumenInterior * 0.5);
    }

    @Override
    public String getTipo() { return "Furgon"; }
}
