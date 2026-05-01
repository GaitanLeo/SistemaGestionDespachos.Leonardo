
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Representa un camión dentro del patio.
 */
public class Camion {

    private String placa;
    private String conductor;
    private int bultosCargados;
    private String destino;
    private LocalDateTime horaIngreso;
    private LocalDateTime horaSalida;

    public Camion(String placa, String conductor, int bultosCargados, String destino) {
        this.placa = placa;
        this.conductor = conductor;
        this.bultosCargados = bultosCargados;
        this.destino = destino;
        this.horaIngreso = LocalDateTime.now();
    }

    public String getPlaca() {
        return placa;
    }

    public String getDestino() {
        return destino;
    }

    public int getBultosCargados() {
        return bultosCargados;
    }

    public LocalDateTime getHoraIngreso() {
        return horaIngreso;
    }

    public LocalDateTime getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(LocalDateTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    /**
     * Calcula el tiempo en el patio.
     * 
     * @return duración
     */
    public Duration tiempoEnPatio() {
        if (horaSalida == null)
            return Duration.ZERO;
        return Duration.between(horaIngreso, horaSalida);
    }

    @Override
    public String toString() {
        return placa + " | " + conductor + " | " + destino +
                " | Bultos: " + bultosCargados;
    }
}