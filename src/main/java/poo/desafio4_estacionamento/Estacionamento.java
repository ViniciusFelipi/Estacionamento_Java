package poo.desafio4_estacionamento;

import java.time.Duration;
import java.time.LocalTime;

/**
 *
 * @author pc
 */
public class Estacionamento extends Servico{

    private LocalTime horaEntrada;
    private LocalTime horaSaida;

    public Estacionamento(LocalTime horaEntrada, LocalTime horaSaida, String placaVeiculo, String modelo) {
        super(placaVeiculo, modelo);
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;
    }

     @Override
    public double calcularTotal() {

        long periodo = Duration.between(horaEntrada, horaSaida).toHours();

        if (Duration.between(horaEntrada, horaSaida).toMinutesPart() > 0) {
            periodo++;
        }

        return periodo * 10;

    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalTime getHoraSaida() {
        return horaSaida;
    }
}
