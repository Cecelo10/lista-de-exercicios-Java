package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF10 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671    *");
        System.out.println("* Classe: MHSF10 - Ano bissexto                     *");
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um ano: ");
        int ano = input.nextInt();
        if ((ano % 4 != 0 || ano % 100 == 0) && ano % 400 != 0) {
            System.out.println(ano + "Não é um bissexto.");
        } else {
            System.out.println(ano + "É um ano bissexto.");
        }

        input.close();
    }
}