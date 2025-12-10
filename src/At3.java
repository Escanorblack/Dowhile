import java.util.Scanner;

public class At3 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double nota;
            
            do {
                System.out.print("Digite uma nota (0 a 10): ");
                nota = sc.nextDouble();


            } while (nota < 0 || nota > 10); 

            System.out.println("Nota aceita: " + nota);
        }
    }
}
