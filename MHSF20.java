package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class MHSF20 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671       *");
        System.out.println("* Classe: MHSF20 - Número de Fibonacci              *");
        Scanner entrada = new Scanner(System.in);
        int primeiro = 0;
        int segundo = 1;
        System.out.println("Digite o número de termos: ");
        int n = entrada.nextInt();
        System.out.println("Sequência de Fibonacci com " + n + "termos: ");

        for(int i = 1; i <= n; ++i) {
            System.out.println(primeiro + " ");
            int proximo = primeiro + segundo;
            primeiro = segundo;
            segundo = proximo;
        }

        entrada.close();
    }
}
