package com.sgp.model;

public class Pessoa{

    private String nome;
    private int calibre;
    private double peso;
    //Construtor da classe

    public  Blindado(String nome, int calibre, double peso){
        this.nome = nome;
        this.calibre = calibre;
        this.peso = peso;
    }

    //Construtor padrao
    public Blindado(){
        this.nome = "Centauro II";
        this.calibre = 120;
        this.peso = 31.5;
    }
    public Blindado(Object object, int i) {
        //TODO Auto-generated constructor stub}
    }

    public void confirmação(){
        sistem.out.println("foi registrado o, " + nome + "que possui um cano calibre de " + calibre + "mm e pesa" + peso+ "T.")
    }
    //getters e setters

    //GET para acesso
    public String getNome(){
        return nome;
    }
    //SET para alteração
    public void setNome(String nome){
        this.nome=nome;
    }
    @Override//sobre escrita
    public String tosString(){
        return"Pessoa[nome = " + nome + ", calibre = " + calibre +", peso = " + peso +"]";
    }

}