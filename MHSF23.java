package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF23 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho  - RA:0023671       *");
        System.out.println("* Classe: MHSF23 - Senha correta                    *");
        Scanner entrada = new Scanner(System.in);
        String senhaCorreta = "0023827";

        String senhaDigitada;
        do {
            System.out.println("Digite a senha: ");
            senhaDigitada = entrada.nextLine();
            if (!senhaDigitada.equals(senhaCorreta)) {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        } while(!senhaDigitada.equals(senhaCorreta));

        System.out.println("Acesso permitido!");
        entrada.close();
    }
}