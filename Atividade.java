//entrda variaveis
public class Atividade {
    public static void Saudar (String nome) {
        System.out.println("Olá," + nome);
    }

    public static void Idade(int idade) {
        System.out.println("Minha idade é:" + idade);

    }
    public static void Mensagem(String nome, int idade) {
        System.out.println("Ola" + nome + " " + idade);


    }




    public static void main(String[] args) {
        Saudar("Ivson");
        Idade(26);
        Saudar("Eloi");
        Mensagem("Eloi", 26);

    }
}
