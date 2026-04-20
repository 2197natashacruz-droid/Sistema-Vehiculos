// Camion.java — Herencia + polimorfismo
public class Camion extends Vehiculo {

    private int numeroDeEjes;

    public Camion(String patente, String marca, String modelo,
                  double capacidadCarga, int numeroDeEjes) {
        super(patente, marca, modelo, capacidadCarga);
        setNumeroDeEjes(numeroDeEjes);
    }

    public int getNumeroDeEjes() { return numeroDeEjes; }

    public void setNumeroDeEjes(int numeroDeEjes) {
        if (numeroDeEjes < 2)
            throw new IllegalArgumentException("Un camión debe tener al menos 2 ejes.");
        this.numeroDeEjes = numeroDeEjes;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("--- CAMION ---");
        System.out.println("  Patente   : " + getPatente());
        System.out.println("  Marca     : " + getMarca());
        System.out.println("  Modelo    : " + getModelo());
        System.out.println("  Capacidad : " + getCapacidadCarga() + " Kg");
        System.out.println("  Ejes      : " + numeroDeEjes);
        System.out.println("  Disponible: " + (isDisponible() ? "Sí" : "No"));
    }

    @Override
    public double calcularConsumoEstimado() {
        return 30.0 + (numeroDeEjes * 5.0);
    }

    @Override
    public String getTipo() { return "Camion"; }
}
