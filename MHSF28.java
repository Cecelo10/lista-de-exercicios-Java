package Marcelo Henrique Seridó Filho;

class MHSF28 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671             *");
        System.out.println("* Classe: MHSF28 - Soma dos pares de 1 e 100              *");
        int numero = 1;

        int soma;
        for(soma = 0; numero <= 100; ++numero) {
            if (numero % 2 == 0) {
                soma += numero;
            }
        }

        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);
    }
}
