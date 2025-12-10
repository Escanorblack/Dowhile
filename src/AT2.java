import java.util.Scanner;

public class AT2 {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao; 

            do {
                System.out.println("\nMenu:");
                System.out.println("1 - Opção 1");
                System.out.println("2 - Opção 2");
                System.out.println("-1 - Sair");
                System.out.print("Escolha uma opção: ");

                opcao = scanner.nextInt();

            } while (opcao != -1);

            System.out.println("Saindo...");
            

            scanner.nextLine(); 

        } 
    }
}
