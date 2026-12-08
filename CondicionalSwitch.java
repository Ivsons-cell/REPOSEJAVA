import java.util.Scanner;

public class CondicionalSwitch {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int opcao;

        System.out.println("=== MENU ===");
        System.out.println("1- Somar");
        System.out.println("2- Subtrair");
        System.out.println("3- Multiplicar");
        System.out.println("4- Dividir");
        System.out.println("Escolha uma opção: ");
        opcao = entrada.nextInt();

        switch (opcao){
            case 1:
                System.out.println("Você escolheu somar!");
                System.out.println("Escreva o primeiro numero: ");
                int n1 = entrada.nextInt();
                System.out.println("Escreva o segundo numero:");
                int n2 = entrada.nextInt();

                int soma = n1 + n2;
                System.out.println("Resultado = " + soma);
                break;

            case 2:
                System.out.println("Você escolheu subtrair!");
                System.out.println("Escreva o terceiro numero: ");
                int n3 = entrada.nextInt();
                System.out.println("Escreva o quarto numero");
                int n4 = entrada.nextInt();

                int subtrair = n3 - n4;
                System.out.println("Resultado = " + subtrair);
                break;

            case 3:
                System.out.println("Você escolheu multiplicar!");
                System.out.println("Digite o primeiro numero: ");
                int n5 = entrada.nextInt();
                System.out.println("Digite o segundo numero: ");
                int n6 = entrada.nextInt();

                int multiplicar = n5 * n6;
                System.out.println("Resultado = " + multiplicar);
                break;

            case 4:
                System.out.println("Você escolheu dividir!");
                System.out.println("Digite o primeiro numero: ");
                double n7 = entrada.nextDouble();

                System.out.println("Digite o segundo numero: ");
                double n8 = entrada.nextDouble();

                if (n8 != 0) {
                    double dividir = n7 / n8;
                    System.out.println("Resultado = " + dividir);
                } else {
                    System.out.println("Não é possível dividir por zero!");
                    break;
                }

            default:
                System.out.println("Opção inválida!");


        }

        entrada.close();
    }
}
