import java.util.Scanner;

public class exercises1 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        // Exercício 1:
        // Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
//        System.out.println("Digite o número para visualizar sua tabuada de 1 a 10: ");
//        var number = scanner.nextInt();
//        System.out.printf("Tabuada do %s:\n", number);
//        for(var i = 0; i <=10; i++) {
//            System.out.printf("%s x %s \n", number, i);
//        }

        /*
        // Exercício 2:
        Escreva um código onde o usuário entra com sua altura e peso, seja feito o calculo do seu IMC(IMC = peso/(altura * altura)) e seja exibida a mensagem de acordo com o resultado:

        - Se for menor ou igual a 18,5 "Abaixo do peso";
        - se for entre 18,6 e 24,9 "Peso ideal";
        - Se for entre 25,0 e 29,9 "Levemente acima do peso";
        - Se for entre 30,0 e 34,9 "Obesidade Grau I";
        - Se for entre 35,0 e 39,9 "Obesidade Grau II (Severa)";
        - Se for maior ou igual a 40,0 "Obesidade III (Mórbida)";
        */

//        System.out.println("Digite sua altura: ");
//        var altura = scanner.nextFloat();
//        System.out.println("Digite seu peso: ");
//        var peso = scanner.nextInt();
//        var imc = peso / (altura * altura);
//        if (imc <= 18.5 ) {
//            System.out.printf("Seu IMC é: %s e você está Abaixo do peso", imc);
//        } else if (imc >= 18.6 && imc <= 24.9) {
//            System.out.printf("Seu IMC é: %s e você está no Peso ideal", imc);
//        } else if (imc >= 25 && imc <= 29.9) {
//            System.out.printf("Seu IMC é: %s e você está Levemente acima do peso", imc);
//        } else if (imc <= 30 && imc <= 34.9) {
//            System.out.printf("Seu IMC é: %s e você está com Obesidade Grau I", imc);
//        } else if (imc >=35 && imc <= 39.9) {
//            System.out.printf("Seu IMC é: %s e você está com Obesidade Grau II (Severa)", imc);
//        } else {
//            System.out.printf("Seu IMC é: %s e você está com Obesidade III (Mórbida)", imc);
//        }

        // Exercício 2:

        System.out.println("Digite um número: ");
        var num1 = scanner.nextInt();

        System.out.println("Digite outro número maior que o anterior: ");
        var num2 = scanner.nextInt();

        if (num2 <= num1) {
            System.out.println("Você precisa digitar um número maior que o primeiro.");
        } else {
            System.out.println("Escolha uma opção: 1-par ou 2-ímpar?");
            var opcao = scanner.nextInt();

            switch (opcao) {
                case 1:

                    for (var i = num2; i >= num1; i--)
                        if (i % 2 == 0) {
                            System.out.println(i);
                        }

                    break;

                case 2:
                    for(var i = num2; i >= num1; i--) {
                        if (i % 2 != 0) {
                            System.out.println(i);
                        }
                    }
                    break;

            default:
                System.out.println("Opção inválida.");
            }
        }

        // Exercício 3:
        // Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro e escolhe entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares (de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados e em ordem decrescente;

        /*
        // Exercício 4:
        System.out.println("Informe um número: ");
        var number = scanner.nextInt();
        var keepVerify = true;

        while (keepVerify) {
            System.out.println("Informe o número para verificação: ");
            var toVerify = scanner.nextInt();
            if (toVerify < number) {
                System.out.printf("Informe um número maior que %s\n", number);
                continue;
            }
            var result = toVerify % number;
            keepVerify = result == 0;
            System.out.printf("%s %% %s = %s", toVerify, number, result);
        }
        */
    }
}
