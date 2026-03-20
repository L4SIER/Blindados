package com.sgp.app;

import java.util.Scanner;

import com.sgp.model.Blindado;

public class Main{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Blindado blindado = new Blindado(nome:"T72B3",calibre: 125 ,peso: 46.5);
        int opcao;
    }
     do{

            imprimirMenu();
            
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(blindado.toString());
                    break;
                case 2:
                    alterarNome(blindado, scanner);
                    break;
                case 3:
                    alterarIdade(blindado, scanner);
                    break;
                case 4:
                    blindado.saudacao();
                    break;
                case 5:
                    alterarAltura(blindado, scanner);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados da pessoa");
        System.out.println("2. Alterar nome");
        System.out.println("3. Alterar calibre");
        System.out.println("4. Mostrar saudação");
        System.out.println("5. Alterar peso");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
        while (opcao != 0);

        scanner.close();
    
    public static int recebeOp(Scanner sc){
        int opcao
        try {
            opcao = interger.parseInt(sc.nextLine());
        } cath (NumberFormatException e) {
            System.out.println(x:"por favor digite");
            opcao = -1;
        }
        return opcao;
    }
}