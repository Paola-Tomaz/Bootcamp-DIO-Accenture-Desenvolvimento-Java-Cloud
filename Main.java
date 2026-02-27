import java.time.OffsetDateTime;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

//    private final static String WELCOME_MESSAGE = "Olá, bem-vindo(a)! Informe seu nome: ";

    public static void main(String[] args) {
//        var scanner = new Scanner(System.in);
//        System.out.println(WELCOME_MESSAGE);
//        var name = scanner.next();
//        System.out.println("Agora informe a sua idade: ");
//        int age = scanner.nextInt();
//        System.out.printf("Olá %s! Sua idade é %s. \n", name, age);

//        var scanner = new Scanner(System.in);
//        System.out.println("Quanto é 2 + 2? ");
//        var result = scanner.nextInt();
//        var isRight = result == 4;
//        System.out.printf("O resultado é 4, você acertou? (%s)", isRight);

//        var scanner = new Scanner(System.in);
//        System.out.println("Informe o primeiro número: ");
//        var value1 = scanner.nextInt();
//        System.out.println("Informe o segundo número: ");
//        var value2 = scanner.nextInt();
//        System.out.printf("%s + %s = %s\n", value1, value2, value1 + value2);

        // Exercício 1:
//        var baseYear = OffsetDateTime.now().getYear();
//        var scanner = new Scanner(System.in);
//        System.out.println("Informe o seu nome: ");
//        var name = scanner.next();
//        System.out.println("Informe o seu ano de nascimento: ");
//        var yearBirth = scanner.nextInt();
//        var age = baseYear - yearBirth;
//        System.out.printf("Olá, %s! Você tem %s anos. \n", name, age);

        // Exercício 2:
//        var scanner = new Scanner(System.in);
//        System.out.println("Digite o tamanho do quadrado: ");
//        var size = scanner.nextInt();
//        var area = (size * size);
//        System.out.printf("O tamanho informado do lado do quadrado é %s, portanto o valor de sua área é: %s.", size, area);

//        var scanner = new Scanner(System.in);
//        System.out.println("Informe seu nome: ");
//        var name = scanner.next();
//        System.out.println("Informe sua idade: ");
//        var age = scanner.nextInt();
//        System.out.println("Você é emancipado? (s/n)");
//        var isEmancipated = scanner.next().equalsIgnoreCase("s");

        // IF E ELSE
//        if ((age >= 18) || (age >= 16 && isEmancipated)) {
//            System.out.printf("Bem-vindo(a)!\n");
//            System.out.printf("%s, você está apto para dirigir!", name);
//        } else {
//            System.out.println("Você não pode dirigir, é menor de 18 anos!");
//        }
//        var canDrive = (age >= 18) || (age >= 16 && isEmancipated);
//        var message = canDrive ? name + ", você pode dirigir \n" : name + ", você não pode dirigir \n ";
//
//        System.out.println(message);
//        System.out.println("Fim da execução");

        // SWITCH CASE
//        var scanner = new Scanner(System.in);
//        System.out.printf("Informe um número de 1 até 7: ");
//        var option = scanner.nextInt();
//        switch(option) {
//            case 1:
//                System.out.println("Domingo");
//                break;
//            case 2:
//                System.out.println("Segunda-feira");
//                break;
//            case 3:
//                System.out.println("Terça-feira)");
//                break;
//            case 4:
//                System.out.println("Quarta-feira");
//                break;
//            case 5:
//                System.out.println("Quinta-feira");
//                break;
//            case 6:
//                System.out.println("Sexta-feira");
//                break;
//            case 7:
//                System.out.println("Sábado");
//                break;
//            default:
//                System.out.println("Opção inválida.");
//        }

        // FOR

//        for (var i = 1; i <= 100; i++) {
//            if (i > 80) break;
//            for (var i = 0; i < args.length; i++)
//                System.out.println(args[i]);

        // WHILE

        var scanner = new Scanner(System.in);
        var name = "";
        while (!name.equalsIgnoreCase("exit")) {
            System.out.println("Informe um nome: ");
            name = scanner.next();
            System.out.println(name);
        }

        }
        }


