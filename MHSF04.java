package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

public class MHSF04 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671        *");
        System.out.println("* Classe: MHSF04 - Pode votar?                      *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();
        if (idade >= 18) {
            System.out.println("Você pode votar! =)");
        } else {
            System.out.println("Você ainda não pode votar! =(");
        }

        scanner.close();
    }
}
