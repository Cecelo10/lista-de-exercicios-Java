
package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

public class MHSF01 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Marcelo Henrique Seridó Filho - RA:0023671  *");
        System.out.println("* Classe: MHSF01 - Numero positivo ou negativo - if *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número: ");
        double numero = scanner.nextDouble();
        if (numero > (double)0.0F) {
            System.out.println("O número é positivo.");
        } else if (numero < (double)0.0F) {
            System.out.println("O número é negativo");
        }

        scanner.close();
    }
}
