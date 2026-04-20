public abstract class Vehiculo {

    private String patente;
    private String marca;
    private String modelo;
    private double capacidadCarga;
    private boolean disponible;

    public Vehiculo(String patente, String marca, String modelo, double capacidadCarga) {
        setPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setCapacidadCarga(capacidadCarga);
        this.disponible = true;
    }

    // Getters
    public String getPatente()       { return patente; }
    public String getMarca()         { return marca; }
    public String getModelo()        { return modelo; }
    public double getCapacidadCarga() { return capacidadCarga; }
    public boolean isDisponible()    { return disponible; }

    // Setters con validación
    public void setPatente(String patente) {
        if (patente == null || patente.trim().isEmpty())
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        this.patente = patente.trim().toUpperCase();
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty())
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        this.marca = marca.trim();
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty())
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        this.modelo = modelo.trim();
    }

    public void setCapacidadCarga(double capacidadCarga) {
        if (capacidadCarga < 0)
            throw new IllegalArgumentException("La capacidad no puede ser negativa.");
        this.capacidadCarga = capacidadCarga;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Método abstracto — polimorfismo por sobrescritura
    public abstract void mostrarDetalle();

    // Bonus: sobrecarga
    public void mostrarDetalle(boolean mostrarEstado) {
        mostrarDetalle();
        if (mostrarEstado)
            System.out.println("  Estado técnico: " + (disponible ? "OPERATIVO" : "NO DISPONIBLE"));
    }

    // Bonus: segundo método polimórfico
    public abstract double calcularConsumoEstimado();

    public String getTipo() { return "Vehiculo"; }
}