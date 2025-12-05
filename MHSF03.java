package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

public class MHSF03 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671        *");
        System.out.println("* Classe: MHSF03 - Maior de dois números            *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        double numero1 = scanner.nextDouble();
        System.out.println("Digite o segundo número: ");
        double numero2 = scanner.nextDouble();
        if (numero1 > numero2) {
            System.out.println("O maior número é: " + numero1);
        } else if (numero2 > numero1) {
            System.out.println("O maior número é: " + numero2);
        } else {
            System.out.println("Os dois números são iguais.");
        }

        scanner.close();
    }
}
