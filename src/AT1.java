import java.util.Scanner;

public class AT1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String senha;
        do {
            System.out.print("Digite a senha: ");
            senha = ler.nextLine();
            if (!"1234".equals(senha)) {
                System.out.println("Senha incorreta. Tente novamente.");
            }
        } while (!"1234".equals(senha));
        System.out.println("Senha correta. Acesso concedido.");
        ler.close();
    }
}
