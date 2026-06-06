package poo.desafio4_estacionamento;

/**
 *
 * @author pc
 */
public class Estetica extends Servico {

    private String tipoLavagem;

    public Estetica(String tipoLavagem, String placaVeiculo, String modelo) {
        super(placaVeiculo, modelo);
        this.tipoLavagem = tipoLavagem;
    }

    @Override
    public double calcularTotal() {

        if (tipoLavagem.equals("Simples")) {
            return 40;

        } else if (tipoLavagem.equals("Completa")) {
            return 70;
        }

        return 0;
    }

    public String getTipoLavagem() {
        return tipoLavagem;
    }
}
