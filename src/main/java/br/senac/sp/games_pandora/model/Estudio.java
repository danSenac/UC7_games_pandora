package br.senac.sp.games_pandora.model;

import java.time.LocalDate;

public class Estudio {

    private int id;
    private String nome;
    private String fundador;
    private LocalDate dataFundacao;
    private String paisOrigem;

    public Estudio(){}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getFundador() { return fundador; }
    public void setFundador(String fundador) { this.fundador = fundador; }

    public LocalDate getDataFundacao() { return dataFundacao; }
    public void setDataFundacao(LocalDate dataFundacao) { this.dataFundacao = dataFundacao; }

    public String getPaisOrigem() { return paisOrigem; }
    public void setPaisOrigem(String paisOrigem) { this.paisOrigem = paisOrigem; }
}