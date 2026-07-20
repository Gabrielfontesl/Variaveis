import java.util.Scanner;

public class Variaveis {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem vindo!");

        System.out.println("Digite seu nome completo:");
        String nome = scanner.next();

        System.out.println("Digite a sua idade:");
        int idade = scanner.nextInt();

        System.out.println("Digite a sua altura:");
        double altura = scanner.nextDouble();

        System.out.println("Digite o seu peso:");
        double peso = scanner.nextDouble();

        System.out.println("Digite o seu email:");
        String email = scanner.next();

        System.out.println("Digite o seu telefone:");
        String telefone = scanner.next();

        System.out.println("Digite o seu estado civil:");
        String estadoCivil = scanner.next();

        System.out.println("Digite o seu CPF:");
        String cpf  = scanner.next();

        scanner.close();

        System.out.println();
        System.out.println("===== DADOS CADRASTRADOS =====");
        System.out.println();

        System.out.println("Seu nome é: " + nome);
        System.out.println("Sua idade é: " + idade + " anos" );
        System.out.println("Sua altura é: " + altura + " m");
        System.out.println("Seu peso é: " + peso + " kg");
        System.out.println("Seu email é: " + email);
        System.out.println("Seu telefone é: " + telefone);
        System.out.println("Seu estado civil é: " + estadoCivil);
        System.out.println("Seu CPF é: " + cpf);

        System.out.println();
        System.out.println("===============================");
    }

}

