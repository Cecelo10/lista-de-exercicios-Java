package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF32 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho  - RA:0023671         *");
        System.out.println("* Classe: MHSF32 - Tabuada                               *");
        Scanner entrada = new Scanner(System.in);
        int i = 1;
        System.out.println("Digite um número para ver a tabuada: ");
        int numero = entrada.nextInt();
        System.out.println("\nTabuada do " + numero + " : ");

        while(i <= 10) {
            System.out.println(numero + " x " + i + " = " + numero * i);
            ++i;
        }

        entrada.close();
    }
}
