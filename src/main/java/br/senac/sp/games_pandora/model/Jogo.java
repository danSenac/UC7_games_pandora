package br.senac.sp.games_pandora.model;

import java.time.LocalDate;

public class Jogo {

    private int id;
    private String titulo;
    private String categoria;
    private double preco;
    private LocalDate dataLancamento;
    private boolean finalizado;

    private int idEstudio;
    private int idPlataforma;

    public Jogo(){}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public LocalDate getDataLancamento() { return dataLancamento; }
    public void setDataLancamento(LocalDate dataLancamento) { this.dataLancamento = dataLancamento; }

    public boolean isFinalizado() { return finalizado; }
    public void setFinalizado(boolean finalizado) { this.finalizado = finalizado; }

    public int getIdEstudio() { return idEstudio; }
    public void setIdEstudio(int idEstudio) { this.idEstudio = idEstudio; }

    public int getIdPlataforma() { return idPlataforma; }
    public void setIdPlataforma(int idPlataforma) { this.idPlataforma = idPlataforma; }
}