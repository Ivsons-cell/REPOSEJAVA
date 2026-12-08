import java.util.Scanner;

public class entradaDedados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual é o seu nome? ");
        String nome = scanner.nextLine();
        System.out.println("Sua idade");
        int idade = scanner.nextInt();
        System.out.println("Sua altura: ");
        double altura = scanner.nextDouble();
        System.out.println("Seu peso: ");
        double peso = scanner.nextDouble();

        //int idade = Integer.parseInt(scanner.nestLine());
        System.out.println("===RELATORIO===");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: "+ altura);
        System.out.println("Peso " + peso);
        scanner.close();
    }
}
