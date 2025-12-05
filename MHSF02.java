package Marcelo Henrique Seridó Filho ;

import java.util.Scanner;

public class MHSF02 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho  - RA:0023671       *");
        System.out.println("* Classe: MHSF02 - Par ou impar                     *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é impar.");
        }

        scanner.close();
    }
}