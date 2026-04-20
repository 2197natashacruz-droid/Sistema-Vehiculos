// Main.java — Menú principal, Scanner, integración
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static List<Vehiculo> vehiculos = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEnteroSeguro();
            switch (opcion) {
                case 1: registrarCamion(); break;
                case 2: registrarFurgon(); break;
                case 3: registrarMoto(); break;
                case 4: mostrarTodos(); break;
                case 5: mostrarDisponibles(); break;
                case 6: marcarNoDisponible(); break;
                case 7: mostrarReporte(); break;
                case 8: System.out.println("Saliendo... ¡Hasta pronto!"); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opcion != 8);
    }

    static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE VEHÍCULOS DE REPARTO ===");
        System.out.println("1. Registrar camión");
        System.out.println("2. Registrar furgón");
        System.out.println("3. Registrar moto de reparto");
        System.out.println("4. Mostrar todos los vehículos");
        System.out.println("5. Mostrar vehículos disponibles");
        System.out.println("6. Marcar vehículo como no disponible");
        System.out.println("7. Mostrar reporte general");
        System.out.println("8. Salir");
        System.out.print("Opción: ");
    }

    static void registrarCamion() {
        System.out.println("\n-- Registrar Camión --");
        String patente = pedirPatenteNueva();
        String marca   = pedirTexto("Marca: ");
        String modelo  = pedirTexto("Modelo: ");
        double cap     = pedirDoublePositivo("Capacidad de carga (Kg): ");
        int ejes       = pedirEnteroMinimo("Número de ejes: ", 2);
        vehiculos.add(new Camion(patente, marca, modelo, cap, ejes));
        System.out.println("Camión registrado con éxito.");
    }

    static void registrarFurgon() {
        System.out.println("\n-- Registrar Furgón --");
        String patente = pedirPatenteNueva();
        String marca   = pedirTexto("Marca: ");
        String modelo  = pedirTexto("Modelo: ");
        double cap     = pedirDoublePositivo("Capacidad de carga (Kg): ");
        double vol     = pedirDoublePositivo("Volumen interior (m³): ");
        vehiculos.add(new Furgon(patente, marca, modelo, cap, vol));
        System.out.println("Furgón registrado con éxito.");
    }

    static void registrarMoto() {
        System.out.println("\n-- Registrar Moto de Reparto --");
        String patente = pedirPatenteNueva();
        String marca   = pedirTexto("Marca: ");
        String modelo  = pedirTexto("Modelo: ");
        double cap     = pedirDoublePositivo("Capacidad de carga (kg): ");
        System.out.print("¿Tiene caja térmica? (s/n): ");
        boolean caja   = sc.nextLine().trim().equalsIgnoreCase("s");
        vehiculos.add(new MotoReparto(patente, marca, modelo, cap, caja));
        System.out.println("Moto registrada con éxito.");
    }

    static void mostrarTodos() {
        if (vehiculos.isEmpty()) { System.out.println("No hay vehículos registrados."); return; }
        System.out.println("\n=== TODOS LOS VEHÍCULOS ===");
        for (Vehiculo v : vehiculos) { // POLIMORFISMO en acción
            v.mostrarDetalle();
            System.out.println("  Consumo estimado: " + v.calcularConsumoEstimado() + " L/100km");
        }
    }

    static void mostrarDisponibles() {
        System.out.println("\n=== VEHÍCULOS DISPONIBLES ===");
        boolean hayAlguno = false;
        for (Vehiculo v : vehiculos)
            if (v.isDisponible()) { v.mostrarDetalle(); hayAlguno = true; }
        if (!hayAlguno) System.out.println("No hay vehículos disponibles.");
    }

    static void marcarNoDisponible() {
        System.out.print("Ingrese la patente: ");
        String p = sc.nextLine().trim().toUpperCase();
        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equals(p)) {
                v.setDisponible(false);
                System.out.println("Vehículo marcado como no disponible.");
                return;
            }
        }
        System.out.println("No se encontró un vehículo con esa patente.");
    }

    static void mostrarReporte() {
        int camiones=0, furgones=0, motos=0, disp=0, noDisp=0;
        for (Vehiculo v : vehiculos) {
            if (v instanceof Camion)      camiones++;
            else if (v instanceof Furgon)   furgones++;
            else if (v instanceof MotoReparto) motos++;
            if (v.isDisponible()) disp++; else noDisp++;
        }
        System.out.println("\n=== REPORTE GENERAL ===");
        System.out.println("Total vehículos : " + vehiculos.size());
        System.out.println("Camiones        : " + camiones);
        System.out.println("Furgones        : " + furgones);
        System.out.println("Motos           : " + motos);
        System.out.println("Disponibles     : " + disp);
        System.out.println("No disponibles  : " + noDisp);
        System.out.println("\nPatente    | Tipo        | Marca       | Modelo      | Disp.");
        System.out.println("-----------|-------------|-------------|-------------|------");
        for (Vehiculo v : vehiculos)
            System.out.printf("%-10s | %-11s | %-11s | %-11s | %s%n",
                    v.getPatente(), v.getTipo(), v.getMarca(), v.getModelo(),
                    v.isDisponible() ? "Sí" : "No");
    }

    // --- Utilidades de entrada segura ---

    static String pedirTexto(String prompt) {
        String val;
        do {
            System.out.print(prompt);
            val = sc.nextLine().trim();
            if (val.isEmpty()) System.out.println("El campo no puede estar vacío.");
        } while (val.isEmpty());
        return val;
    }

    static String pedirPatenteNueva() {
        String p;
        while (true) {
            p = pedirTexto("Patente: ").toUpperCase();
            boolean existe = false;
            for (Vehiculo v : vehiculos)
                if (v.getPatente().equals(p)) { existe = true; break; }
            if (!existe) return p;
            System.out.println("Esa patente ya está registrada.");
        }
    }

    static double pedirDoublePositivo(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v > 0) return v;
                System.out.println("El valor debe ser mayor a 0.");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    static int pedirEnteroMinimo(String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min) return v;
                System.out.println("El valor mínimo es " + min + ".");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    static int leerEnteroSeguro() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Opción inválida. Ingrese un número: "); }
        }
    }
}
