
import java.time.LocalDateTime;
import java.util.*;

/**
 * Lógica del patio de cargue.
 */
public class PatioCargue {

    private Pila<Camion> patio;
    private List<Camion> despachados;

    public PatioCargue(int capacidad) {
        patio = new Pila<>(capacidad);
        despachados = new ArrayList<>();
    }

    /**
     * Registra ingreso de camión
     */
    public void registrarIngreso(Camion camion) {

        if (patio.estaLlena()) {
            throw new IllegalStateException(
                    "Patio lleno: el camión " + camion.getPlaca() + " debe esperar fuera del patio.");
        }

        // Validar placa repetida
        List<Camion> temp = new ArrayList<>();

        while (!patio.isEmpty()) {
            Camion c = patio.pop();
            if (c.getPlaca().equals(camion.getPlaca())) {

                // reconstruir pila
                for (int i = temp.size() - 1; i >= 0; i--) {
                    patio.push(temp.get(i));
                }
                patio.push(c);

                throw new IllegalArgumentException("Placa repetida en el patio.");
            }
            temp.add(c);
        }

        for (int i = temp.size() - 1; i >= 0; i--) {
            patio.push(temp.get(i));
        }

        patio.push(camion);
    }

    /**
     * Despacha camión
     */
    public Camion despachar() {
        try {
            Camion c = patio.pop();
            c.setHoraSalida(LocalDateTime.now());
            despachados.add(c);
            return c;
        } catch (IllegalStateException e) {
            throw new IllegalStateException("No hay camiones para despachar.");
        }
    }

    /**
     * Consulta siguiente
     */
    public Camion consultarSiguiente() {
        try {
            return patio.peek();
        } catch (IllegalStateException e) {
            throw new IllegalStateException("El patio está vacío.");
        }
    }

    /**
     * Lista camiones
     */
    public List<Camion> listarPatio() {

        List<Camion> lista = new ArrayList<>();
        List<Camion> temp = new ArrayList<>();

        while (!patio.isEmpty()) {
            Camion c = patio.pop();
            lista.add(c);
            temp.add(c);
        }

        for (int i = temp.size() - 1; i >= 0; i--) {
            patio.push(temp.get(i));
        }

        return lista;
    }

    public String ocupacion() {
        return "En patio: " + patio.size() +
                " | Disponibles: " + (patio.getCapacidad() - patio.size());
    }

    /**
     * Reporte final
     */
    public String generarReporte() {

        if (despachados.isEmpty())
            return "No hay despachos.";

        despachados.sort(Comparator.comparing(Camion::getHoraSalida));

        Map<String, Integer> totales = new HashMap<>();
        StringBuilder sb = new StringBuilder();

        for (Camion c : despachados) {
            sb.append(c).append("\n");

            totales.put(
                    c.getDestino(),
                    totales.getOrDefault(c.getDestino(), 0) + c.getBultosCargados());
        }

        sb.append("\nTotales por destino:\n");

        for (String d : totales.keySet()) {
            sb.append(d).append(": ").append(totales.get(d)).append("\n");
        }

        return sb.toString();
    }
}