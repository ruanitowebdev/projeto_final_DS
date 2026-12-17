package com.example.projetofinal;



/**
 * Representa um registro de manutenção preventiva ou corretiva do veículo.
 */
public class Manutencao {

    private long id;
    private String servico;
    private String categoria;
    private double valor;
    private int quilometragem;
    private String data;

    public Manutencao() {
    }

    public Manutencao(long id, String servico, String categoria, double valor, int quilometragem, String data) {
        this.id = id;
        this.servico = servico;
        this.categoria = categoria;
        this.valor = valor;
        this.quilometragem = quilometragem;
        this.data = data;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getServico() {
        return servico;
    }

    public void setServico(String servico) {
        this.servico = servico;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(int quilometragem) {
        this.quilometragem = quilometragem;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}