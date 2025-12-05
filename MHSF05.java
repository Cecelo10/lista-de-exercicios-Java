package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

public class MHSF05 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Marcelo Henrique Seridó Filho - RA:0023671         *");
        System.out.println("* Classe: MHSF05 - Notas e aprovação                *");
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a primeira nota: ");
        double nota1 = entrada.nextDouble();
        System.out.println("Digite a segunda nota: ");
        double nota2 = entrada.nextDouble();
        double media = (nota1 + nota2) / (double)2.0F;
        System.out.println("Média: " + media);
        if (media >= (double)7.0F) {
            System.out.println("Aprovado!");
        } else if (media >= (double)5.0F) {
            System.out.println("Recuperação!");
        } else {
            System.out.println("Recupeção");
        }

        entrada.close();
    }
}