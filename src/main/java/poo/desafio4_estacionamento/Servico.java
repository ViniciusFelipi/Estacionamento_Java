package poo.desafio4_estacionamento;

/**
 *
 * @author vinicius
 */
public abstract class Servico {
    
    private String placaVeiculo;
    private String modelo;

    public Servico(String placaVeiculo, String modelo) {
        this.placaVeiculo = placaVeiculo;
        this.modelo = modelo;
    }
    
    public abstract double calcularTotal();

    public String getPlacaVeiculo() {
        return placaVeiculo;
    }

    public String getModelo() {
        return modelo;
    }
            
}
