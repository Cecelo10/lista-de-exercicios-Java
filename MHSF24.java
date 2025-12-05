package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF24 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho  - RA:0023671    *");
        System.out.println("* Classe: MHSF24 - Verificar se um número é pisitivo*");
        Scanner entrada = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número: ");
            numero = entrada.nextInt();
            if (numero <= 0) {
                System.out.println("Número não é positivo. Tente novamente.");
            }
        } while(numero <= 0);

        System.out.println("Número positivo digitado: " + numero);
        entrada.close();
    }
}
