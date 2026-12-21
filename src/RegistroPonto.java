import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class RegistroPonto {
    private LocalDate data;
    private LocalTime horaEntrada;
    private LocalTime horaSaida;

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public RegistroPonto (LocalDate data,  LocalTime horaEntrada, LocalTime horaSaida) {
        this.data = data;
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;
    }

    public String calcularHorasTrabalhadas() {
        Duration duracao = Duration.between(horaEntrada, horaSaida);
        long horas = duracao.toHours();
        long minutos = duracao.toMinutesPart();
        return String.format("%02d:%02d", horas, minutos);
    }

    @Override
    public String toString() {
        return String.format("Dia: %s | Entrada: %s | Saída: %s | Total: %s",
                data.format(FORMATO_DATA),
                horaEntrada.format(FORMATO_HORA),
                horaSaida.format(FORMATO_HORA),
                calcularHorasTrabalhadas());
    }
}
