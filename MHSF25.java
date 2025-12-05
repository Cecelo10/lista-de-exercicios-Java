package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF25 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671       *");
        System.out.println("* Classe: MHSF25 - Tabuada                          *");
        Scanner entrada = new Scanner(System.in);
        int i = 1;
        System.out.println("Digite um número para ver a tabuada: ");
        int numero = entrada.nextInt();
        System.out.println("Tabuada de " + numero + ":");

        while(i <= 10) {
            System.out.println(numero + " X " + i + " = " + numero * i);
            ++i;
        }

        entrada.close();
    }
}
