package com.sgp.model;

public class Blindado {

    private String nome;
    private double peso;
    private int calibre;

    public Blindado() {
    }

    public Blindado(String nome, double peso, int calibre) {
        this.nome = nome;
        this.peso = peso;
        this.calibre = calibre;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
        }
    }

    public int getCalibre() {
        return calibre;
    }

    public void setCalibre(int calibre) {
        this.calibre = calibre;
    }

    public void exibirDetalhes() {
        System.out.println("Blindado: " + this.nome + " | : R$" + this.peso + " | Qtd: " + this.calibre);
    }

    @Override
    public String toString() {
        return "Produto [nome=" + nome + ", peso=" +peso + ", calibre=" + calibre + "]";
    }
}
