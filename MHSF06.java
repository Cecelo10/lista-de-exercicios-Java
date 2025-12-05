package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

public class MHSF06 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho  - RA:0023671        *");
        System.out.println("* Classe: MHSF06 - Miltiplo de 3 e/ou 5             *");
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int numero = entrada.nextInt();
        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número é multiplo de 3 e de 5.");
        } else if (numero % 3 == 0) {
            System.out.println("O número é multiplo de 3.");
        } else if (numero % 5 == 0) {
            System.out.println("O número é multiplo de 5.");
        } else {
            System.out.println("O número não é multiplo de 3 nem de 5. ");
        }

        entrada.close();
    }
}
