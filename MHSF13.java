package Marcelo Henrique Seridó Filho;

class MHSF13 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho  - RA:0023671     *");
        System.out.println("* Classe: MHSF13 - Calcule a soma de 1 até 100      *");
        int soma = 0;

        for(int i = 1; i <= 100; ++i) {
            soma += i;
        }

        System.out.println("A soma dos 100 primeiros números naturais é: " + soma);
    }
}
