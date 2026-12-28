import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RegistroPonto {
    private LocalDate data;
    private LocalTime horaEntrada;
    private LocalTime horaSaida;
    private int horasExtras;

    private static final int JORNADA_PADRAO_HORAS = 8;
    private static final int DESCANSO_HORAS = 2;
    private static final LocalTime ENTRADA_PADRAO = LocalTime.of(8, 0);
    private static final DateTimeFormatter SAIDA_PADRAO = LocalTime.of(18, 0);

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public RegistroPonto (LocalDate data,  int horasExtras) {
        this.data = data;
        this.horasExtras = horasExtras;
        this.horaEntrada = ENTRADA_PADRAO;
        this.horaSaida = SAIDA_PADRAO.plusHours(horasExtras); // Saída padrão (18:00) + horas extras realizadas no dia
    }

    public int getTotalHorasTrabalhadas() {
        return JORNADA_PADRAO_HORAS + horasExtras
    }

//    public String calcularHorasTrabalhadas() {
//        Duration duracao = Duration.between(horaEntrada, horaSaida);
//        long horas = duracao.toHours();
//        long minutos = duracao.toMinutesPart();
//        return String.format("%02d:%02d", horas, minutos);
//    }

    @Override
    public String toString() {
        return String.format("Dia: %s | Entrada: %s | Saída: %s | Total: %s",
                data.format(FORMATO_DATA),
                horaEntrada.format(FORMATO_HORA),
                horaSaida.format(FORMATO_HORA),
                DESCANSO_HORAS,
                horasExtras,
                getTotalHorasTrabalhadas());
    }
}
