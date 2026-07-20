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

        System.out.println("O seu nome é " + nome + ", sua idade é " + idade + ", sua altura é " + altura + ", o seu peso é " + peso + ", o seu email é " + email + ", o seu telefone é " + telefone + ", o seu estado civil é "  + estadoCivil + ", o seu CPF é " +cpf);

    }

}

