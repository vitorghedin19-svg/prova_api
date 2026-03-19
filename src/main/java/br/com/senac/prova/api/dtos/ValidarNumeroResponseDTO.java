package br.com.senac.prova.api.dtos;

public class ValidarNumeroResponseDTO {

    private double restoDivisao;
    private String imparPar;

    public double getRestoDivisao() {
        return restoDivisao;
    }

    public void setRestoDivisao(double restoDivisao) {
        this.restoDivisao = restoDivisao;
    }

    public String getImparPar() {
        return imparPar;
    }

    public void setImparPar(String imparPar) {
        this.imparPar = imparPar;
    }
}
