import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome de usuário: ");
        String user = sc.nextLine();
        System.out.println("Digite sua senha: ");
        String senha = sc.nextLine();

        try {
            validarSenha(senha);
            System.out.println("Usuário criado");
        } catch (SenhaInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void validarSenha(String senha) {
        if (senha.length() < 8) {
            throw new SenhaInvalidaException("A sua senha deve conter no mínimo 8 caracteres.");
        }
    }
}
