package com.API.GET.controller;

// Classe que representa o modelo de dados de um Filme
public class Filme {
    private String titulo;
    private int ano;
    private String genero;

    // Construtor vazio (necessário para o Spring converter o JSON)
    public Filme() {}

    // Getters e Setters (necessários para o Spring ler e escrever os dados)
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
