import java.util.Scanner;

public class At4 {
    public static void main(String[] args) {

        int soma = 0;
        int numero;

        Scanner ler = new Scanner(System.in); 
            
        do {
            System.out.print("Digite um número (-1 para sair): ");
            

            numero = ler.nextInt();

            soma += numero;

        } while (numero != -1); 
   
        ler.nextLine(); 

        soma = soma + 1; 

        System.out.println("Soma total: " + soma);
    } 
}

