package br.senac.sp.games_pandora.model;

import java.time.LocalDate;

public class Plataforma {

    private int id;
    private String nome;
    private String fabricante;
    private LocalDate dataLancamento;
    private double valor;

    public Plataforma(){}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public LocalDate getDataLancamento() { return dataLancamento; }
    public void setDataLancamento(LocalDate dataLancamento) { this.dataLancamento = dataLancamento; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
}