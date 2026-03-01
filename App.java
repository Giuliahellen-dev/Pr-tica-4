import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    
        String nome1;
        String nome2;

        int idade1;
        int idade2;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome 1:");
        nome1 = scanner.nextLine();

        System.out.println("Digite o nome 2:");
        nome2 = scanner.nextLine();

        System.out.println("Digite a idade 1:");
        idade1 = scanner.nextInt();

        System.out.println("Digite a idade 2:");
        idade2 = scanner.nextInt();

        System.out.printf("Nome1: %s, Idade 1: %d%n" , nome1, idade1 );
        System.out.printf("Nome2: %s, Idade 2: %d%n" , nome2, idade2 );

    }
}
