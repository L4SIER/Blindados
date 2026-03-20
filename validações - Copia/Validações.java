package com.sgp.validações;

public class Validações {
    private Validações{

    }

    public static boolean nomeValido(string nome){
        return !(nome == null || nome.trim().isEmpty() || nome.mathces(regex:".*\\d+.*"));
    }
    
    public static String mensagemErroNome(String nome){
        if(nome == null || nome.trim().isEmpty()){
            return "Erro: Nome não pode estar vazio!";
        }
        return "";
    }
    public static boolean CalibreValido(int calibre){
        return calibre >= 0 && calibre <= 350;
    }
        public static String mensagemErroCalibre(int calibre){
        if(calibre < 0){
            return "Erro: calibre não pode ser negativa!";
        } else if (calibre > 350){
            return "Erro: calibre invalido";
        }
        return "";
}
