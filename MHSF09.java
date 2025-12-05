package Marcelo Henrique Seridó Filho;

import java.util.Arrays;
import java.util.Scanner;

class MHSF09 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Marcelo Henrique Seridó Filho - RA:0023671       *");
        System.out.println("* Classe: MHSF09 - Login simples                    *");
        Scanner input = new Scanner(System.in);
        int[] numeros = new int[3]; // vetor com 3 posições
        System.out.print("Digite o primeiro número: ");
        numeros[0] = input.nextInt();
        System.out.print("Digite o segundo número: ");
        numeros[1] = input.nextInt();
        System.out.print("Digite o terceiro número: ");
        numeros[2] = input.nextInt();
        Arrays.sort(numeros);
        System.out.println("Ordem crescente: " + numeros[0] + ", " + numeros[1] + ", " + numeros[2]);
        input.close();
    }
}
