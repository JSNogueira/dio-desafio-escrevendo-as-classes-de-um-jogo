import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        String nome = new String();
        String tipo = new String();
        int idade;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do herói:");
        nome = scanner.nextLine();

        System.out.print("Digite a idade do herói:");
        idade = scanner.nextInt();

        System.out.println("Selecione o tipo de herói:");
        System.out.println("1 - guerreiro");
        System.out.println("2 - mago");
        System.out.println("3 - monge");
        System.out.println("4 - ninja");
        int op = scanner.nextInt();

        switch (op) {
            case 1:
                tipo = "guerreiro";
                break;
            case 2:
                tipo = "mago";
                break;
            case 3:
                tipo = "monge";
                break;
            case 4:
                tipo = "ninja";
                break;
        
            default:
                System.out.println("Opção inválida!");
                break;
        }

        scanner.close();

        Heroi heroi = new Heroi(nome, idade, tipo);

        heroi.atacar();

    }
}
