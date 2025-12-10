
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int anterior = 0;
        int atual = 1; 
        int proximo = 0; 
          int contagem;
        Scanner ler = new Scanner(System.in);
        System.out.println("Didite o valor onde deve sr contado");
        contagem = ler.nextInt();
        System.out.println("Anterior");
        do{
           System.out.print(atual);
           proximo = atual+anterior;
           anterior = atual;
           atual = proximo;
    

        }while(proximo <=contagem);
    }
}
