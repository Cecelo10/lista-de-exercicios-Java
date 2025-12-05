package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF39 {
    static void main() {
        System.out.println("***********************************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671                    *");
        System.out.println("* Classe: MHSF39 - Ler números e mostrar o maior (até digitar negativo)*");
        Scanner input = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número (negativo para sair) : ");
            numero = input.nextInt();
        } while(numero >= 0);

        System.out.println("Nenhum número positivo foi digitado.");

        input.close();
    }
}