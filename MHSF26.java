package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF26 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671    *");
        System.out.println("* Classe: MHSF26 - Número primo                     *");
        Scanner entrada = new Scanner(System.in);
        int i = 1;
        int divisores = 0;
        System.out.println("Digite um número: ");

        int numero;
        for(numero = entrada.nextInt(); i <= numero; ++i) {
            if (numero % i == 0) {
                ++divisores;
            }
        }

        if (divisores == 2) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo");
        }

        entrada.close();
    }
}
