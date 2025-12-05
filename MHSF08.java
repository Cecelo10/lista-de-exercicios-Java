package Marcelo Henrique Seridó Filho;

import java.util.Scanner;

public class MHSF08 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Marcelo Henrique Seridó Filho - RA:0023671       *");
        System.out.println("* Classe: MHSF08 - Login simples                    *");
        Scanner entrada = new Scanner(System.in);
        String usuarioCorreto = "Laryssa";
        String senhaCorreta = "0023827";
        System.out.println("Digite o usuário: ");
        String usuario = entrada.next();
        System.out.println("Digite a senha: ");
        String senha = entrada.next();
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login realizado com sucesso! ");
        } else {
            System.out.println("Usuário ou senha incorretos");
        }

        entrada.close();
    }
}
