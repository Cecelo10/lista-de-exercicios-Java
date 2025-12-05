package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF35 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671          *");
        System.out.println("* Classe: MHSF35 -  Numero positivo obrigatorio           *");
        Scanner input = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número positivo: ");
            numero = input.nextInt();
            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente");
            }
        } while(numero <= 0);

        System.out.println("Número válido digitado: " + numero);
        input.close();
    }
}

