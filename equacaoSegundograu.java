import java.util.Scanner;

public class equacaoSegundograu {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double a, b, c;
        double delta, x1, x2;

        System.out.println("=== EQUAÇÃO DO SEGUNDO GRAU ===");

        System.out.println("Digite o valor de a: ");
        a = entrada.nextDouble();

        System.out.println("Digite o valor de b: ");
        b = entrada.nextDouble();

        System.out.println("Digite o valor de c: ");
        c = entrada.nextDouble();

        if (a == 0) {
            System.out.println("Não é uma equação do segundo grau!");
        } else {

            delta = (b * b) - (4 * a * c);

            System.out.println("Delta = " + delta);

            if (delta < 0) {
                System.out.println("Não existem raízes reais!");

            } else if (delta == 0) {

                x1 = -b / (2 * a);

                System.out.println("Existe apenas uma raiz real:");
                System.out.println("X = " + x1);

            } else {

                x1 = (-b + Math.sqrt(delta)) / (2 * a);
                x2 = (-b - Math.sqrt(delta)) / (2 * a);

                System.out.println("Duas raízes reais encontradas!");
                System.out.println("X1 = " + x1);
                System.out.println("X2 = " + x2);
            }
        }

        entrada.close();
    }
}