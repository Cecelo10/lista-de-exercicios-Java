package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

class MHSF34 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671          *");
        System.out.println("* Classe: MHSF34 -  Pedir senha até aceitar               *");
        Scanner input = new Scanner(System.in);

        int senha;
        do {
            System.out.println("Digite a senha: ");
            senha = input.nextInt();
            if (senha != 1111) {
                System.out.println("Senha incorreta. Tente novamente.");
            }
        } while(senha != 111);

        System.out.println("Acesso liberado!");
        input.close();
    }
}
