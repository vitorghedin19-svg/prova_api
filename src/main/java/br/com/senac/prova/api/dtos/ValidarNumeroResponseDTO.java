package br.com.senac.prova.api.dtos;

public class ValidarNumeroResponseDTO {

    private double restoDivisao;
    private String impaPar;

    public double getRestoDivisao() {
        return restoDivisao;
    }

    public void setRestoDivisao(double restoDivisao) {
        this.restoDivisao = restoDivisao;
    }

    public String getImpaPar() {
        return impaPar;
    }

    public void setImpaPar(String impaPar) {
        this.impaPar = impaPar;
    }
}
